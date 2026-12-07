.class public final Landroidx/compose/ui/platform/r;
.super Ljava/lang/Object;
.source "AndroidComposeViewAccessibilityDelegateCompat.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3654:1\n65#2,10:3655\n27#3:3665\n1#4:3666\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n*L\n3538#1:3655,10\n3545#1:3665\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000e\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a5\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0002*\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0002*\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008#\u0010\u001d\u001a!\u0010\'\u001a\u00020\u0002*\u0006\u0012\u0002\u0008\u00030$2\u0008\u0010&\u001a\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(\"\u0018\u0010*\u001a\u00020\u0002*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010\u001d\"*\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028F@FX\u0087\u000e\u00a2\u0006\u0012\u0012\u0004\u00080\u00101\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0;",
        "Lkotlin/Function1;",
        "",
        "selector",
        "p",
        "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/semantics/b0;",
        "currentSemanticsNodes",
        "Landroidx/collection/x1;",
        "outputBeforeMap",
        "outputAfterMap",
        "Landroid/content/res/Resources;",
        "resources",
        "",
        "z",
        "(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V",
        "Landroidx/compose/ui/semantics/z;",
        "node",
        "w",
        "(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z",
        "Landroidx/compose/ui/text/f;",
        "u",
        "(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;",
        "",
        "t",
        "(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;",
        "m",
        "s",
        "(Landroidx/compose/ui/semantics/z;)Z",
        "n",
        "Landroidx/compose/ui/semantics/s;",
        "oldConfig",
        "x",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z",
        "o",
        "Landroidx/compose/ui/semantics/a;",
        "",
        "other",
        "l",
        "(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z",
        "v",
        "isRtl",
        "value",
        "q",
        "()Z",
        "y",
        "(Z)V",
        "r",
        "()V",
        "DisableContentCapture",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3654:1\n65#2,10:3655\n27#3:3665\n1#4:3666\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n*L\n3538#1:3655,10\n3545#1:3665\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->l(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/semantics/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->n(Landroidx/compose/ui/semantics/z;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/semantics/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->o(Landroidx/compose/ui/semantics/z;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->p(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/semantics/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->s(Landroidx/compose/ui/semantics/z;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->t(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->u(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/ui/semantics/z;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->v(Landroidx/compose/ui/semantics/z;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->w(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->x(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/platform/r;->z(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V

    .line 4
    return-void
.end method

.method private static final l(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/semantics/a<",
            "*>;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/semantics/a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Landroidx/compose/ui/semantics/a;

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 27
    return v2

    .line 28
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_3

    .line 40
    return v2

    .line 41
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_4

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 50
    move-result-object p0

    .line 51
    if-nez p0, :cond_4

    .line 53
    return v2

    .line 54
    :cond_4
    return v0
.end method

.method private static final m(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->b()Landroidx/compose/ui/semantics/z;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {p0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Collection;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 29
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 32
    move-result-object v1

    .line 33
    invoke-static {p0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/util/Collection;

    .line 39
    if-eqz v1, :cond_1

    .line 41
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 47
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 50
    move-result-object v0

    .line 51
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Ljava/lang/CharSequence;

    .line 57
    if-eqz p0, :cond_3

    .line 59
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_2

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 p0, 0x0

    .line 67
    return-object p0

    .line 68
    :cond_3
    :goto_0
    sget p0, Landroidx/compose/ui/i0$c;->o:I

    .line 70
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method private static final n(Landroidx/compose/ui/semantics/z;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->f()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result p0

    .line 15
    xor-int/lit8 p0, p0, 0x1

    .line 17
    return p0
.end method

.method private static final o(Landroidx/compose/ui/semantics/z;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    .line 25
    move-result-object v3

    .line 26
    invoke-static {v0, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 38
    return v2

    .line 39
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 42
    move-result-object p0

    .line 43
    sget-object v0, Landroidx/compose/ui/platform/r$b;->b:Landroidx/compose/ui/platform/r$b;

    .line 45
    invoke-static {p0, v0}, Landroidx/compose/ui/platform/r;->p(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;

    .line 48
    move-result-object p0

    .line 49
    const/4 v0, 0x0

    .line 50
    if-eqz p0, :cond_2

    .line 52
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_1

    .line 58
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    .line 61
    move-result-object v1

    .line 62
    invoke-static {p0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 65
    move-result-object p0

    .line 66
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 68
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result p0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move p0, v0

    .line 74
    :goto_0
    if-nez p0, :cond_2

    .line 76
    return v2

    .line 77
    :cond_2
    return v0
.end method

.method private static final p(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/l0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/node/l0;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/node/l0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object p0

    .line 5
    :goto_0
    if-eqz p0, :cond_1

    .line 7
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static final q()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/n;->a:Landroidx/compose/ui/contentcapture/n$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/contentcapture/n$a;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static synthetic r()V
    .locals 0
    .annotation build Landroidx/compose/ui/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Use ContentCapture.isEnabled instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "!ContentCaptureManager.isEnabled"
            imports = {
                "androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final s(Landroidx/compose/ui/semantics/z;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lx0/a;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v3

    .line 25
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/compose/ui/semantics/n;

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v0, :cond_0

    .line 34
    move v0, v3

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    .line 44
    move-result-object v1

    .line 45
    invoke-static {p0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Ljava/lang/Boolean;

    .line 51
    if-eqz p0, :cond_3

    .line 53
    sget-object p0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 61
    move-result p0

    .line 62
    if-nez v2, :cond_1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/n;->p()I

    .line 68
    move-result v1

    .line 69
    if-ne v1, p0, :cond_2

    .line 71
    return v0

    .line 72
    :cond_2
    :goto_1
    return v3

    .line 73
    :cond_3
    return v0
.end method

.method private static final t(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->L()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 22
    move-result-object v3

    .line 23
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lx0/a;

    .line 29
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 36
    move-result-object v4

    .line 37
    invoke-static {v3, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Landroidx/compose/ui/semantics/n;

    .line 43
    const/4 v4, 0x1

    .line 44
    if-eqz v2, :cond_5

    .line 46
    sget-object v5, Landroidx/compose/ui/platform/r$a;->a:[I

    .line 48
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 51
    move-result v2

    .line 52
    aget v2, v5, v2

    .line 54
    if-eq v2, v4, :cond_3

    .line 56
    const/4 v5, 0x2

    .line 57
    if-eq v2, v5, :cond_1

    .line 59
    const/4 v5, 0x3

    .line 60
    if-ne v2, v5, :cond_0

    .line 62
    if-nez v0, :cond_5

    .line 64
    sget v0, Landroidx/compose/ui/i0$c;->h:I

    .line 66
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 73
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 76
    throw p0

    .line 77
    :cond_1
    sget-object v2, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-static {}, Landroidx/compose/ui/semantics/n;->g()I

    .line 85
    move-result v2

    .line 86
    if-nez v3, :cond_2

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/n;->p()I

    .line 92
    move-result v5

    .line 93
    if-ne v5, v2, :cond_5

    .line 95
    if-nez v0, :cond_5

    .line 97
    sget v0, Landroidx/compose/ui/i0$c;->p:I

    .line 99
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    sget-object v2, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    invoke-static {}, Landroidx/compose/ui/semantics/n;->g()I

    .line 112
    move-result v2

    .line 113
    if-nez v3, :cond_4

    .line 115
    goto :goto_0

    .line 116
    :cond_4
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/n;->p()I

    .line 119
    move-result v5

    .line 120
    if-ne v5, v2, :cond_5

    .line 122
    if-nez v0, :cond_5

    .line 124
    sget v0, Landroidx/compose/ui/i0$c;->q:I

    .line 126
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 129
    move-result-object v0

    .line 130
    :cond_5
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    .line 137
    move-result-object v5

    .line 138
    invoke-static {v2, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Ljava/lang/Boolean;

    .line 144
    if-eqz v2, :cond_9

    .line 146
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    move-result v2

    .line 150
    sget-object v5, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 152
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 158
    move-result v5

    .line 159
    if-nez v3, :cond_6

    .line 161
    goto :goto_1

    .line 162
    :cond_6
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/n;->p()I

    .line 165
    move-result v3

    .line 166
    if-ne v3, v5, :cond_7

    .line 168
    goto :goto_2

    .line 169
    :cond_7
    :goto_1
    if-nez v0, :cond_9

    .line 171
    if-eqz v2, :cond_8

    .line 173
    sget v0, Landroidx/compose/ui/i0$c;->m:I

    .line 175
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 178
    move-result-object v0

    .line 179
    goto :goto_2

    .line 180
    :cond_8
    sget v0, Landroidx/compose/ui/i0$c;->j:I

    .line 182
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 185
    move-result-object v0

    .line 186
    :cond_9
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->G()Landroidx/compose/ui/semantics/j0;

    .line 193
    move-result-object v3

    .line 194
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 197
    move-result-object v2

    .line 198
    check-cast v2, Landroidx/compose/ui/semantics/m;

    .line 200
    if-eqz v2, :cond_10

    .line 202
    sget-object v3, Landroidx/compose/ui/semantics/m;->d:Landroidx/compose/ui/semantics/m$a;

    .line 204
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    invoke-static {}, Landroidx/compose/ui/semantics/m;->a()Landroidx/compose/ui/semantics/m;

    .line 210
    move-result-object v3

    .line 211
    if-eq v2, v3, :cond_f

    .line 213
    if-nez v0, :cond_10

    .line 215
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    .line 218
    move-result-object v0

    .line 219
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Ljava/lang/Number;

    .line 225
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 228
    move-result v3

    .line 229
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 232
    move-result-object v5

    .line 233
    check-cast v5, Ljava/lang/Number;

    .line 235
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 238
    move-result v5

    .line 239
    sub-float/2addr v3, v5

    .line 240
    const/4 v5, 0x0

    .line 241
    cmpg-float v3, v3, v5

    .line 243
    if-nez v3, :cond_a

    .line 245
    move v2, v5

    .line 246
    goto :goto_3

    .line 247
    :cond_a
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/m;->b()F

    .line 250
    move-result v2

    .line 251
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 254
    move-result-object v3

    .line 255
    check-cast v3, Ljava/lang/Number;

    .line 257
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 260
    move-result v3

    .line 261
    sub-float/2addr v2, v3

    .line 262
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 265
    move-result-object v3

    .line 266
    check-cast v3, Ljava/lang/Number;

    .line 268
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 271
    move-result v3

    .line 272
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Ljava/lang/Number;

    .line 278
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 281
    move-result v0

    .line 282
    sub-float/2addr v3, v0

    .line 283
    div-float/2addr v2, v3

    .line 284
    :goto_3
    cmpg-float v0, v2, v5

    .line 286
    if-gez v0, :cond_b

    .line 288
    move v2, v5

    .line 289
    :cond_b
    const/high16 v0, 0x3f800000    # 1.0f

    .line 291
    cmpl-float v3, v2, v0

    .line 293
    if-lez v3, :cond_c

    .line 295
    move v2, v0

    .line 296
    :cond_c
    cmpg-float v3, v2, v5

    .line 298
    if-nez v3, :cond_d

    .line 300
    const/4 v0, 0x0

    .line 301
    goto :goto_4

    .line 302
    :cond_d
    cmpg-float v0, v2, v0

    .line 304
    const/16 v3, 0x64

    .line 306
    if-nez v0, :cond_e

    .line 308
    move v0, v3

    .line 309
    goto :goto_4

    .line 310
    :cond_e
    int-to-float v0, v3

    .line 311
    mul-float/2addr v2, v0

    .line 312
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 315
    move-result v0

    .line 316
    const/16 v2, 0x63

    .line 318
    invoke-static {v0, v4, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 321
    move-result v0

    .line 322
    :goto_4
    sget v2, Landroidx/compose/ui/i0$c;->t:I

    .line 324
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 327
    move-result-object v0

    .line 328
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {p1, v2, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 335
    move-result-object v0

    .line 336
    goto :goto_5

    .line 337
    :cond_f
    if-nez v0, :cond_10

    .line 339
    sget v0, Landroidx/compose/ui/i0$c;->g:I

    .line 341
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 344
    move-result-object v0

    .line 345
    :cond_10
    :goto_5
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 348
    move-result-object v2

    .line 349
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {v2, v1}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 356
    move-result v1

    .line 357
    if-eqz v1, :cond_11

    .line 359
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->m(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 362
    move-result-object v0

    .line 363
    :cond_11
    check-cast v0, Ljava/lang/String;

    .line 365
    return-object v0
.end method

.method private static final u(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/ui/text/f;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/util/List;

    .line 31
    if-eqz p0, :cond_0

    .line 33
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Landroidx/compose/ui/text/f;

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    if-nez v0, :cond_1

    .line 43
    return-object p0

    .line 44
    :cond_1
    return-object v0
.end method

.method private static final v(Landroidx/compose/ui/semantics/z;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/node/l0;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 13
    if-ne p0, v0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static final w(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/List;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-nez v0, :cond_2

    .line 31
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->u(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;

    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/r;->t(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_2

    .line 43
    invoke-static {p0}, Landroidx/compose/ui/platform/r;->s(Landroidx/compose/ui/semantics/z;)Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move p1, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    :goto_1
    move p1, v1

    .line 53
    :goto_2
    invoke-static {p0}, Landroidx/compose/ui/semantics/e0;->m(Landroidx/compose/ui/semantics/z;)Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 59
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 69
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->L()Z

    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_4

    .line 75
    if-eqz p1, :cond_4

    .line 77
    :cond_3
    return v1

    .line 78
    :cond_4
    return v2
.end method

.method private static final x(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/s;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/Map$Entry;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/compose/ui/semantics/j0;

    .line 27
    invoke-virtual {v1, v0}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public static final y(Z)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/n;->a:Landroidx/compose/ui/contentcapture/n$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/compose/ui/contentcapture/n$a;->c(Z)V

    .line 6
    return-void
.end method

.method private static final z(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;",
            "Landroidx/collection/x1;",
            "Landroidx/collection/x1;",
            "Landroid/content/res/Resources;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/collection/x1;->P()V

    .line 4
    invoke-virtual {p2}, Landroidx/collection/x1;->P()V

    .line 7
    const/4 v0, -0x1

    .line 8
    invoke-virtual {p0, v0}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/compose/ui/semantics/b0;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 25
    new-instance v1, Landroidx/compose/ui/platform/r$c;

    .line 27
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/r$c;-><init>(Landroidx/collection/q0;)V

    .line 30
    new-instance p0, Landroidx/compose/ui/platform/r$d;

    .line 32
    invoke-direct {p0, p3}, Landroidx/compose/ui/platform/r$d;-><init>(Landroid/content/res/Resources;)V

    .line 35
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 38
    move-result-object p3

    .line 39
    invoke-static {v0, v1, p0, p3}, Landroidx/compose/ui/semantics/o0;->g(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;

    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 46
    move-result p3

    .line 47
    const/4 v0, 0x1

    .line 48
    if-gt v0, p3, :cond_1

    .line 50
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 52
    move-object v2, p0

    .line 53
    check-cast v2, Ljava/util/ArrayList;

    .line 55
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroidx/compose/ui/semantics/z;

    .line 61
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 64
    move-result v1

    .line 65
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroidx/compose/ui/semantics/z;

    .line 71
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->s()I

    .line 74
    move-result v2

    .line 75
    invoke-virtual {p1, v1, v2}, Landroidx/collection/x1;->k0(II)V

    .line 78
    invoke-virtual {p2, v2, v1}, Landroidx/collection/x1;->k0(II)V

    .line 81
    if-eq v0, p3, :cond_1

    .line 83
    add-int/lit8 v0, v0, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    return-void
.end method

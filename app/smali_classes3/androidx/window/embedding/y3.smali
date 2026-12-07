.class public final Landroidx/window/embedding/y3;
.super Ljava/lang/Object;
.source "SafeActivityEmbeddingComponentProvider.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008P\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u000f\u0010\u000f\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u000f\u0010\u0010\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000cJ\u000f\u0010\u0011\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000cJ\u000f\u0010\u0012\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u000f\u0010\u0013\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u000cJ\u000f\u0010\u0014\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u000cJ\u000f\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u000cJ\u000f\u0010\u0016\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u000cJ\u000f\u0010\u0017\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u000cJ\u000f\u0010\u0018\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u000cJ\u000f\u0010\u0019\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u000cJ\u000f\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u000cJ\u000f\u0010\u001b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u000cJ\u000f\u0010\u001c\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u000cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u000cJ\u000f\u0010\u001e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u000cJ\u000f\u0010\u001f\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u000cJ\u000f\u0010 \u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008 \u0010\u000cJ\u000f\u0010!\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008!\u0010\u000cJ\u000f\u0010\"\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u000cJ\u000f\u0010#\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008#\u0010\u000cJ\u000f\u0010$\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008$\u0010\u000cJ\u000f\u0010%\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008%\u0010\u000cJ\u000f\u0010&\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008&\u0010\u000cJ\u000f\u0010\'\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\'\u0010\u000cJ\u000f\u0010(\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008(\u0010\u000cJ\u000f\u0010)\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008)\u0010\u000cJ\u000f\u0010*\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008*\u0010\u000cJ\u000f\u0010+\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008+\u0010\u000cJ\u000f\u0010,\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008,\u0010\u000cJ\u000f\u0010-\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008-\u0010\u000cJ\u000f\u0010.\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008.\u0010\u000cJ\u000f\u0010/\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008/\u0010\u000cJ\u000f\u00100\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00080\u0010\u000cJ\u000f\u00101\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00081\u0010\u000cJ\u000f\u00102\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00082\u0010\u000cJ\u000f\u00103\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00083\u0010\u000cJ\u000f\u00104\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00084\u0010\u000cJ\u000f\u00105\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00085\u0010\u000cJ\u000f\u00106\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00086\u0010\u000cJ\u000f\u00107\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00087\u0010\u000cJ\u000f\u00108\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00088\u0010\u000cJ\u000f\u00109\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00089\u0010\u000cJ\u000f\u0010:\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008:\u0010\u000cJ\u000f\u0010;\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008;\u0010\u000cJ\u000f\u0010<\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008<\u0010\u000cJ\u000f\u0010=\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008=\u0010\u000cJ\u000f\u0010>\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008>\u0010\u000cJ\u000f\u0010?\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008?\u0010\u000cJ\u000f\u0010@\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008@\u0010\u000cJ\u000f\u0010A\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008A\u0010\u000cJ\u000f\u0010B\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008B\u0010\u000cJ\u000f\u0010C\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008C\u0010\u000cJ\u000f\u0010D\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008D\u0010\u000cJ\u000f\u0010E\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008E\u0010\u000cJ\u000f\u0010F\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008F\u0010\u000cJ\u000f\u0010G\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008G\u0010\u000cJ\u000f\u0010H\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008H\u0010\u000cJ\u000f\u0010I\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008I\u0010\u000cJ\u000f\u0010J\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008J\u0010\u000cJ\u000f\u0010K\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008K\u0010\u000cJ\u000f\u0010L\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008L\u0010\u000cJ\u000f\u0010M\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008M\u0010\u000cJ\u000f\u0010N\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008N\u0010\u000cJ\u000f\u0010O\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008O\u0010\u000cJ\u000f\u0010P\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008P\u0010\u000cJ\u000f\u0010Q\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008Q\u0010\u000cJ\u000f\u0010R\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008R\u0010\u000cJ\u000f\u0010S\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008S\u0010\u000cJ\u000f\u0010T\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008T\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0018\u0010b\u001a\u0006\u0012\u0002\u0008\u00030_8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR\u0013\u0010f\u001a\u0004\u0018\u00010c8F\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010e\u00a8\u0006g"
    }
    d2 = {
        "Landroidx/window/embedding/y3;",
        "",
        "Ljava/lang/ClassLoader;",
        "loader",
        "Landroidx/window/core/e;",
        "consumerAdapter",
        "Landroidx/window/extensions/WindowExtensions;",
        "windowExtensions",
        "<init>",
        "(Ljava/lang/ClassLoader;Landroidx/window/core/e;Landroidx/window/extensions/WindowExtensions;)V",
        "",
        "l0",
        "()Z",
        "S2",
        "w0",
        "A2",
        "i2",
        "C2",
        "e2",
        "W1",
        "G0",
        "C0",
        "m1",
        "s1",
        "o1",
        "y1",
        "u1",
        "E2",
        "I1",
        "G2",
        "a2",
        "U1",
        "O1",
        "E0",
        "c1",
        "i1",
        "g1",
        "A1",
        "q1",
        "w1",
        "g2",
        "O2",
        "I2",
        "y0",
        "o2",
        "K2",
        "m2",
        "Q2",
        "c2",
        "Q0",
        "O0",
        "C1",
        "k1",
        "S1",
        "y2",
        "G1",
        "Q1",
        "u2",
        "a1",
        "Y0",
        "W0",
        "M1",
        "s2",
        "k2",
        "w2",
        "U0",
        "S0",
        "A0",
        "K1",
        "e1",
        "Y1",
        "q2",
        "E1",
        "M2",
        "M0",
        "I0",
        "K0",
        "v0",
        "o0",
        "p0",
        "q0",
        "r0",
        "s0",
        "t0",
        "u0",
        "a",
        "Ljava/lang/ClassLoader;",
        "b",
        "Landroidx/window/core/e;",
        "c",
        "Landroidx/window/extensions/WindowExtensions;",
        "Landroidx/window/f;",
        "d",
        "Landroidx/window/f;",
        "safeWindowExtensionsProvider",
        "Ljava/lang/Class;",
        "n0",
        "()Ljava/lang/Class;",
        "activityEmbeddingComponentClass",
        "Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;",
        "m0",
        "()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;",
        "activityEmbeddingComponent",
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


# instance fields
.field private final a:Ljava/lang/ClassLoader;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/core/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/extensions/WindowExtensions;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/window/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ClassLoader;Landroidx/window/core/e;Landroidx/window/extensions/WindowExtensions;)V
    .locals 1
    .param p1    # Ljava/lang/ClassLoader;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/core/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/extensions/WindowExtensions;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "loader"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "consumerAdapter"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowExtensions"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Landroidx/window/embedding/y3;->a:Ljava/lang/ClassLoader;

    .line 21
    iput-object p2, p0, Landroidx/window/embedding/y3;->b:Landroidx/window/core/e;

    .line 23
    iput-object p3, p0, Landroidx/window/embedding/y3;->c:Landroidx/window/extensions/WindowExtensions;

    .line 25
    new-instance p2, Landroidx/window/f;

    .line 27
    invoke-direct {p2, p1}, Landroidx/window/f;-><init>(Ljava/lang/ClassLoader;)V

    .line 30
    iput-object p2, p0, Landroidx/window/embedding/y3;->d:Landroidx/window/f;

    .line 32
    return-void
.end method

.method public static synthetic A(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->r2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final A0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/p2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "ActivityStack#getTag is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final A1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/x2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitAttributes.SplitType is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final A2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/n3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/n3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#setEmbeddingRules is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic B()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->R1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final B0()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStack;

    .line 3
    const-string v1, "getTag"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Ljava/lang/String;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final B1()Z
    .locals 8

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 3
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 12
    move-result-object v2

    .line 13
    const-string v3, "getRatio"

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 19
    move-result-object v3

    .line 20
    const-string v5, "splitEqually"

    .line 22
    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 25
    move-result-object v0

    .line 26
    const-class v5, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$HingeSplitType;

    .line 28
    const-class v6, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 30
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 37
    move-result-object v6

    .line 38
    const-string v7, "getFallbackSplitType"

    .line 40
    invoke-virtual {v5, v7, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 43
    move-result-object v5

    .line 44
    const-class v7, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$ExpandContainersSplitType;

    .line 46
    invoke-virtual {v7, v4}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 49
    move-result-object v4

    .line 50
    sget-object v7, Li4/b;->a:Li4/b;

    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 55
    invoke-virtual {v7, v2}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 61
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 64
    invoke-virtual {v7, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_0

    .line 70
    invoke-virtual {v7, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_0

    .line 76
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v7, v6}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_0

    .line 85
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v7, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_0

    .line 94
    const-class v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 96
    invoke-virtual {v7, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_0

    .line 102
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 105
    invoke-virtual {v7, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_0

    .line 111
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 113
    invoke-virtual {v7, v5, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_0

    .line 119
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 122
    invoke-virtual {v7, v4}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_0

    .line 128
    const/4 v0, 0x1

    .line 129
    return v0

    .line 130
    :cond_0
    const/4 v0, 0x0

    .line 131
    return v0
.end method

.method private static final B2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Ljava/util/Set;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "setEmbeddingRules"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static synthetic C(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->L2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final C0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/n2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final C1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/k2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class WindowAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final C2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/b3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/b3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#setSplitInfoCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic D()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->x1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final D0()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setShouldAlwaysExpand"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Li4/b;->a:Li4/b;

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const-class v2, Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 28
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method private static final D1()Z
    .locals 6

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/WindowAttributes;

    .line 3
    const-string v1, "getDimAreaBehavior"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-class v3, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 12
    const-string v4, "getWindowAttributes"

    .line 14
    invoke-virtual {v3, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 17
    move-result-object v2

    .line 18
    const-class v3, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 20
    const-class v4, Landroidx/window/extensions/embedding/WindowAttributes;

    .line 22
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 25
    move-result-object v4

    .line 26
    const-string v5, "setWindowAttributes"

    .line 28
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 31
    move-result-object v3

    .line 32
    sget-object v4, Li4/b;->a:Li4/b;

    .line 34
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 37
    invoke-virtual {v4, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_0

    .line 43
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 45
    invoke-virtual {v4, v1, v5}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_0

    .line 51
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 54
    invoke-virtual {v4, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_0

    .line 60
    invoke-virtual {v4, v2, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 66
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 69
    invoke-virtual {v4, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 75
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 77
    invoke-virtual {v4, v3, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_0

    .line 83
    const/4 v0, 0x1

    .line 84
    return v0

    .line 85
    :cond_0
    const/4 v0, 0x0

    .line 86
    return v0
.end method

.method private static final D2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/y3;->b:Landroidx/window/core/e;

    .line 3
    invoke-virtual {v0}, Landroidx/window/core/e;->c()Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 14
    move-result-object p0

    .line 15
    const-string v1, "setSplitInfoCallback"

    .line 17
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 24
    move-result-object p0

    .line 25
    sget-object v0, Li4/b;->a:Li4/b;

    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public static synthetic E(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->n2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final E0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/u2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final E1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/t1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/t1;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "clearActivityStackAttributesCalculator is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final E2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/c3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/c3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#setSplitInfoCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic F(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->D2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final F0()Z
    .locals 4

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/core/util/function/Predicate;

    .line 5
    const-class v2, Landroidx/window/extensions/core/util/function/Predicate;

    .line 7
    filled-new-array {v1, v2}, [Ljava/lang/Class;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 14
    move-result-object v1

    .line 15
    const-class v2, Ljava/lang/String;

    .line 17
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 20
    move-result-object v2

    .line 21
    const-string v3, "setTag"

    .line 23
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    move-result-object v0

    .line 27
    sget-object v2, Li4/b;->a:Li4/b;

    .line 29
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v2, v1}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 38
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 47
    const-class v1, Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 49
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    const/4 v0, 0x1

    .line 56
    return v0

    .line 57
    :cond_0
    const/4 v0, 0x0

    .line 58
    return v0
.end method

.method private static final F1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "clearActivityStackAttributesCalculator"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Li4/b;->a:Li4/b;

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method private static final F2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/core/util/function/Consumer;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "setSplitInfoCallback"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static synthetic G()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->P1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final G0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/y1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityRule is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final G1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/u1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/u1;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final G2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/p3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/p3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic H()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->N1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final H0()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityRule;

    .line 3
    const-string v1, "shouldAlwaysExpand"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final H1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "clearEmbeddedActivityWindowInfoCallback"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Li4/b;->a:Li4/b;

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method private static final H2(Landroidx/window/embedding/y3;)Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    const-class v1, Landroidx/window/extensions/core/util/function/Function;

    .line 7
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 10
    move-result-object v1

    .line 11
    const-string v2, "setSplitAttributesCalculator"

    .line 13
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 20
    move-result-object p0

    .line 21
    const-string v1, "clearSplitAttributesCalculator"

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {p0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object p0

    .line 28
    sget-object v1, Li4/b;->a:Li4/b;

    .line 30
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 42
    invoke-virtual {v1, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_0

    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public static synthetic I()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->r1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final I0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/s2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityStackAttributes.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final I1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/i2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/i2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#clearSplitInfoCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final I2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/x1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitInfo#getToken is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic J()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->Z0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final J0()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 7
    move-result-object v1

    .line 8
    const-class v2, Landroid/graphics/Rect;

    .line 10
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 13
    move-result-object v2

    .line 14
    const-string v3, "setRelativeBounds"

    .line 16
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 19
    move-result-object v2

    .line 20
    const-class v3, Landroidx/window/extensions/embedding/WindowAttributes;

    .line 22
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 25
    move-result-object v3

    .line 26
    const-string v4, "setWindowAttributes"

    .line 28
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 31
    move-result-object v0

    .line 32
    sget-object v3, Li4/b;->a:Li4/b;

    .line 34
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 37
    invoke-virtual {v3, v1}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 43
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v3, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_0

    .line 52
    const-class v1, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 54
    invoke-virtual {v3, v2, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_0

    .line 60
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 63
    invoke-virtual {v3, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 69
    const-class v1, Landroidx/window/extensions/embedding/ActivityStackAttributes$Builder;

    .line 71
    invoke-virtual {v3, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_0

    .line 77
    const/4 v0, 0x1

    .line 78
    return v0

    .line 79
    :cond_0
    const/4 v0, 0x0

    .line 80
    return v0
.end method

.method private static final J1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "clearSplitInfoCallback"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Li4/b;->a:Li4/b;

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method private static final J2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo;

    .line 3
    const-string v1, "getToken"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroid/os/IBinder;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic K(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->N2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final K0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/a2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityStackAttributesCalculatorParams is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final K1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/o3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/o3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "getActivityStackToken is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final K2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/w3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/w3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "unregisterActivityStackCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic L(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->B2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final L0()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;

    .line 3
    const-string v1, "getParentContainerInfo"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getActivityStackTag"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getLaunchOptions"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v0

    .line 22
    sget-object v2, Li4/b;->a:Li4/b;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    const-class v4, Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 35
    invoke-virtual {v2, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    const-class v1, Ljava/lang/String;

    .line 52
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_0

    .line 67
    const-class v1, Landroid/os/Bundle;

    .line 69
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 75
    const/4 v0, 0x1

    .line 76
    return v0

    .line 77
    :cond_0
    const/4 v0, 0x0

    .line 78
    return v0
.end method

.method private static final L1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Ljava/lang/String;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getActivityStackToken"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    const-class v1, Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 30
    invoke-virtual {v0, p0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method private static final L2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/core/util/function/Consumer;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "unregisterActivityStackCallback"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static synthetic M()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->R0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final M0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/o1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityStackAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final M1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/c2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitAttributes#getAnimationParams is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final M2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/w1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/w1;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "updateActivityStackAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic N()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->H0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final N0()Z
    .locals 4

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 3
    const-string v1, "getRelativeBounds"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getWindowAttributes"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v0

    .line 16
    sget-object v2, Li4/b;->a:Li4/b;

    .line 18
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 21
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 27
    const-class v3, Landroid/graphics/Rect;

    .line 29
    invoke-virtual {v2, v1, v3}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 44
    const-class v1, Landroidx/window/extensions/embedding/WindowAttributes;

    .line 46
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 52
    const/4 v0, 0x1

    .line 53
    return v0

    .line 54
    :cond_0
    const/4 v0, 0x0

    .line 55
    return v0
.end method

.method private static final N1()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 3
    const-string v1, "getAnimationParams"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/AnimationParams;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final N2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 7
    const-class v1, Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "updateActivityStackAttributes"

    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Li4/b;->a:Li4/b;

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static synthetic O()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->d2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final O0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/x3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class ActivityStack.Token is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final O1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/a3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitRule#getDefaultSplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final O2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/j2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/j2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "#updateSplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic P()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->F0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final P0()Z
    .locals 8

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 3
    const-string v1, "toBundle"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-class v2, Landroid/os/Bundle;

    .line 12
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "readFromBundle"

    .line 18
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v3

    .line 22
    const-class v4, Landroid/os/IBinder;

    .line 24
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 27
    move-result-object v4

    .line 28
    const-string v5, "createFromBinder"

    .line 30
    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 33
    move-result-object v4

    .line 34
    const-string v5, "INVALID_ACTIVITY_STACK_TOKEN"

    .line 36
    invoke-virtual {v0, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 39
    move-result-object v5

    .line 40
    sget-object v6, Li4/b;->a:Li4/b;

    .line 42
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 45
    invoke-virtual {v6, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_0

    .line 51
    invoke-virtual {v6, v1, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_0

    .line 57
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v6, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_0

    .line 66
    invoke-virtual {v6, v3, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_0

    .line 72
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 75
    invoke-virtual {v6, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_0

    .line 81
    invoke-virtual {v6, v4, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_0

    .line 87
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 90
    invoke-virtual {v6, v5}, Li4/b;->f(Ljava/lang/reflect/Field;)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_0

    .line 96
    const/4 v0, 0x1

    .line 97
    return v0

    .line 98
    :cond_0
    const/4 v0, 0x0

    .line 99
    return v0
.end method

.method private static final P1()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitRule;

    .line 3
    const-string v1, "getDefaultSplitAttributes"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final P2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroid/os/IBinder;

    .line 7
    const-class v1, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "updateSplitAttributes"

    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Li4/b;->a:Li4/b;

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static synthetic Q(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->F1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final Q0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/t2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class AnimationBackground is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final Q1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/j3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitAttributes#getDividerAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final Q2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/r3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/r3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "updateSplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic R()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->l1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final R0()Z
    .locals 10

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/AnimationBackground;

    .line 3
    const-class v1, Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;

    .line 5
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 7
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 10
    move-result-object v3

    .line 11
    const-string v4, "createColorBackground"

    .line 13
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object v3

    .line 17
    const-string v4, "ANIMATION_BACKGROUND_DEFAULT"

    .line 19
    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 22
    move-result-object v4

    .line 23
    const-string v5, "getColor"

    .line 25
    const/4 v6, 0x0

    .line 26
    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 29
    move-result-object v5

    .line 30
    const-class v7, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 32
    const-string v8, "getAnimationBackground"

    .line 34
    invoke-virtual {v7, v8, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 37
    move-result-object v6

    .line 38
    const-class v7, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 40
    const-class v8, Landroidx/window/extensions/embedding/AnimationBackground;

    .line 42
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 45
    move-result-object v8

    .line 46
    const-string v9, "setAnimationBackground"

    .line 48
    invoke-virtual {v7, v9, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 51
    move-result-object v7

    .line 52
    sget-object v8, Li4/b;->a:Li4/b;

    .line 54
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 57
    invoke-virtual {v8, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 60
    move-result v9

    .line 61
    if-eqz v9, :cond_0

    .line 63
    invoke-virtual {v8, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 69
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 72
    invoke-virtual {v8, v4}, Li4/b;->f(Ljava/lang/reflect/Field;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_0

    .line 78
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 81
    invoke-virtual {v8, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_0

    .line 87
    invoke-virtual {v8, v5, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_0

    .line 93
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 96
    invoke-virtual {v8, v6}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_0

    .line 102
    invoke-virtual {v8, v6, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_0

    .line 108
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 111
    invoke-virtual {v8, v7}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_0

    .line 117
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 119
    invoke-virtual {v8, v7, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_0

    .line 125
    const/4 v0, 0x1

    .line 126
    return v0

    .line 127
    :cond_0
    const/4 v0, 0x0

    .line 128
    return v0
.end method

.method private static final R1()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 3
    const-string v1, "getDividerAttributes"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final R2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo$Token;

    .line 7
    const-class v1, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "updateSplitAttributes"

    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Li4/b;->a:Li4/b;

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static synthetic S()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->V1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final S0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/r2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class AnimationParams.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final S1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/g2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/g2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final S2()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->A0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->K1()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->e1()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->Y1()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->q2()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->E1()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->M2()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    invoke-direct {p0}, Landroidx/window/embedding/y3;->M0()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    invoke-direct {p0}, Landroidx/window/embedding/y3;->I0()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    invoke-direct {p0}, Landroidx/window/embedding/y3;->K0()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    const/4 v0, 0x1

    .line 62
    return v0

    .line 63
    :cond_0
    const/4 v0, 0x0

    .line 64
    return v0
.end method

.method public static synthetic T(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->R2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final T0()Z
    .locals 6

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/embedding/AnimationBackground;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setAnimationBackground"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 17
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 20
    move-result-object v3

    .line 21
    const-string v4, "setOpenAnimationResId"

    .line 23
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    move-result-object v3

    .line 27
    const-string v4, "setCloseAnimationResId"

    .line 29
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v0, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 36
    move-result-object v4

    .line 37
    const-string v5, "setChangeAnimationResId"

    .line 39
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v5, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 46
    move-result-object v0

    .line 47
    sget-object v2, Li4/b;->a:Li4/b;

    .line 49
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 52
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_0

    .line 58
    const-class v5, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 60
    invoke-virtual {v2, v1, v5}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_0

    .line 66
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 69
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_0

    .line 75
    const-class v1, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 77
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 83
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 86
    invoke-virtual {v2, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_0

    .line 92
    const-class v1, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 94
    invoke-virtual {v2, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_0

    .line 100
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_0

    .line 109
    const-class v1, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 111
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_0

    .line 117
    const/4 v0, 0x1

    .line 118
    return v0

    .line 119
    :cond_0
    const/4 v0, 0x0

    .line 120
    return v0
.end method

.method private static final T1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroid/app/Activity;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getEmbeddedActivityWindowInfo"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    const-class v1, Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;

    .line 30
    invoke-virtual {v0, p0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public static synthetic U(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->F2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final U0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/v2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class AnimationParams is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final U1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/z1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic V()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->v1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final V0()Z
    .locals 7

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/AnimationParams;

    .line 3
    const-string v1, "DEFAULT_ANIMATION_RESOURCES_ID"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getAnimationBackground"

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v2

    .line 16
    const-string v4, "getOpenAnimationResId"

    .line 18
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v4

    .line 22
    const-string v5, "getCloseAnimationResId"

    .line 24
    invoke-virtual {v0, v5, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object v5

    .line 28
    const-string v6, "getChangeAnimationResId"

    .line 30
    invoke-virtual {v0, v6, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 33
    move-result-object v0

    .line 34
    sget-object v3, Li4/b;->a:Li4/b;

    .line 36
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-virtual {v3, v1}, Li4/b;->f(Ljava/lang/reflect/Field;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 45
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 48
    invoke-virtual {v3, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_0

    .line 54
    const-class v1, Landroidx/window/extensions/embedding/AnimationBackground;

    .line 56
    invoke-virtual {v3, v2, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 62
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 65
    invoke-virtual {v3, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_0

    .line 71
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 73
    invoke-virtual {v3, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_0

    .line 79
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 82
    invoke-virtual {v3, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_0

    .line 88
    invoke-virtual {v3, v5, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_0

    .line 94
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 97
    invoke-virtual {v3, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_0

    .line 103
    invoke-virtual {v3, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_0

    .line 109
    const/4 v0, 0x1

    .line 110
    return v0

    .line 111
    :cond_0
    const/4 v0, 0x0

    .line 112
    return v0
.end method

.method private static final V1()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPlaceholderRule;

    .line 3
    const-string v1, "getFinishPrimaryWithPlaceholder"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic W()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->b2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final W0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/o2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class DividerAttributes.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final W1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/l3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitRule#getLayoutDirection is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic X()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->b1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final X0()Z
    .locals 8

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 12
    move-result-object v2

    .line 13
    const-class v3, Landroidx/window/extensions/embedding/DividerAttributes;

    .line 15
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 22
    move-result-object v3

    .line 23
    const-string v4, "setWidthDp"

    .line 25
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v0, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 32
    move-result-object v4

    .line 33
    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 35
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 38
    move-result-object v6

    .line 39
    const-string v7, "setPrimaryMinRatio"

    .line 41
    invoke-virtual {v0, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 44
    move-result-object v6

    .line 45
    const-string v7, "setPrimaryMaxRatio"

    .line 47
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v0, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 54
    move-result-object v5

    .line 55
    const-string v7, "setDividerColor"

    .line 57
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v7, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 64
    move-result-object v0

    .line 65
    sget-object v1, Li4/b;->a:Li4/b;

    .line 67
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 70
    invoke-virtual {v1, v2}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_0

    .line 76
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v1, v3}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_0

    .line 85
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v1, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_0

    .line 94
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 96
    invoke-virtual {v1, v4, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_0

    .line 102
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 105
    invoke-virtual {v1, v6}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_0

    .line 111
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 113
    invoke-virtual {v1, v6, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 116
    move-result v2

    .line 117
    if-eqz v2, :cond_0

    .line 119
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 122
    invoke-virtual {v1, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_0

    .line 128
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 130
    invoke-virtual {v1, v5, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_0

    .line 136
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 139
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 142
    move-result v2

    .line 143
    if-eqz v2, :cond_0

    .line 145
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 147
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_0

    .line 153
    const/4 v0, 0x1

    .line 154
    return v0

    .line 155
    :cond_0
    const/4 v0, 0x0

    .line 156
    return v0
.end method

.method private static final X1()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitRule;

    .line 3
    const-string v1, "getLayoutDirection"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic Y()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->l2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final Y0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/m3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class DividerAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final Y1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/k3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/k3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#getParentContainerInfo is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic Z(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->T1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final Z0()Z
    .locals 7

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/DividerAttributes;

    .line 3
    const-string v1, "getDividerType"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getWidthDp"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getPrimaryMinRatio"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v4

    .line 22
    const-string v5, "getPrimaryMaxRatio"

    .line 24
    invoke-virtual {v0, v5, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object v5

    .line 28
    const-string v6, "getDividerColor"

    .line 30
    invoke-virtual {v0, v6, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 33
    move-result-object v0

    .line 34
    sget-object v2, Li4/b;->a:Li4/b;

    .line 36
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_0

    .line 45
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 47
    invoke-virtual {v2, v1, v6}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 53
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 56
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 62
    invoke-virtual {v2, v3, v6}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_0

    .line 68
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 71
    invoke-virtual {v2, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 77
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 79
    invoke-virtual {v2, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_0

    .line 85
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v2, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_0

    .line 94
    invoke-virtual {v2, v5, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_0

    .line 100
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_0

    .line 109
    invoke-virtual {v2, v0, v6}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_0

    .line 115
    const/4 v0, 0x1

    .line 116
    return v0

    .line 117
    :cond_0
    const/4 v0, 0x0

    .line 118
    return v0
.end method

.method private static final Z1(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getParentContainerInfo"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    const-class v1, Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 30
    invoke-virtual {v0, p0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public static synthetic a()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->V0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic a0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->P0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final a1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/g3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class EmbeddedActivityWindowInfo is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final a2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/v3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitInfo#getSplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic b(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->L1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->X0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final b1()Z
    .locals 6

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;

    .line 3
    const-string v1, "getActivity"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "isEmbedded"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getTaskBounds"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v4

    .line 22
    const-string v5, "getActivityStackBounds"

    .line 24
    invoke-virtual {v0, v5, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object v0

    .line 28
    sget-object v2, Li4/b;->a:Li4/b;

    .line 30
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 39
    const-class v5, Landroid/app/Activity;

    .line 41
    invoke-virtual {v2, v1, v5}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 47
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 56
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 58
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_0

    .line 64
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 67
    invoke-virtual {v2, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_0

    .line 73
    const-class v1, Landroid/graphics/Rect;

    .line 75
    invoke-virtual {v2, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_0

    .line 81
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 84
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_0

    .line 90
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_0

    .line 96
    const/4 v0, 0x1

    .line 97
    return v0

    .line 98
    :cond_0
    const/4 v0, 0x0

    .line 99
    return v0
.end method

.method private static final b2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo;

    .line 3
    const-string v1, "getSplitAttributes"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic c()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->v2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic c0(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->Z1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final c1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/v1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class EmbeddingRule is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final c2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/s1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitInfo#getSplitInfoToken is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic d(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->P2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->D0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final d1()Z
    .locals 3

    .prologue
    .line 1
    const-string v0, "a"

    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Landroidx/window/embedding/t0;

    .line 6
    invoke-virtual {v2, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Ljava/lang/String;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final d2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo;

    .line 3
    const-string v1, "getSplitInfoToken"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/SplitInfo$Token;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic e(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->p2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->h1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final e1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/i3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "ParentContainerInfo is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final e2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/y2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitRule#getSplitRatio is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic f()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->t2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic f0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->L0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final f1()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ParentContainerInfo;

    .line 3
    const-string v1, "getWindowMetrics"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getConfiguration"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getWindowLayoutInfo"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v0

    .line 22
    sget-object v2, Li4/b;->a:Li4/b;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    invoke-static {}, Landroidx/window/embedding/y;->a()Ljava/lang/Class;

    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v2, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 43
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_0

    .line 52
    const-class v1, Landroid/content/res/Configuration;

    .line 54
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_0

    .line 60
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 63
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 69
    const-class v1, Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 71
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_0

    .line 77
    const/4 v0, 0x1

    .line 78
    return v0

    .line 79
    :cond_0
    const/4 v0, 0x0

    .line 80
    return v0
.end method

.method private static final f2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitRule;

    .line 3
    const-string v1, "getSplitRatio"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic g()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->x2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic g0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->J0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final g1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/h2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitAttributesCalculatorParams is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final g2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/m2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/m2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "#invalidateTopVisibleSplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic h()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->J2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic h0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->X1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final h1()Z
    .locals 8

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;

    .line 3
    const-string v1, "getParentWindowMetrics"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getParentConfiguration"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getDefaultSplitAttributes"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v4

    .line 22
    const-string v5, "areDefaultConstraintsSatisfied"

    .line 24
    invoke-virtual {v0, v5, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object v5

    .line 28
    const-string v6, "getParentWindowLayoutInfo"

    .line 30
    invoke-virtual {v0, v6, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 33
    move-result-object v6

    .line 34
    const-string v7, "getSplitRuleTag"

    .line 36
    invoke-virtual {v0, v7, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 39
    move-result-object v0

    .line 40
    sget-object v2, Li4/b;->a:Li4/b;

    .line 42
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 45
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_0

    .line 51
    invoke-static {}, Landroidx/window/embedding/y;->a()Ljava/lang/Class;

    .line 54
    move-result-object v7

    .line 55
    invoke-virtual {v2, v1, v7}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_0

    .line 61
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 64
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_0

    .line 70
    const-class v1, Landroid/content/res/Configuration;

    .line 72
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_0

    .line 78
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 81
    invoke-virtual {v2, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_0

    .line 87
    const-class v1, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 89
    invoke-virtual {v2, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_0

    .line 95
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 98
    invoke-virtual {v2, v5}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_0

    .line 104
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 106
    invoke-virtual {v2, v5, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_0

    .line 112
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 115
    invoke-virtual {v2, v6}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_0

    .line 121
    const-class v1, Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 123
    invoke-virtual {v2, v6, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_0

    .line 129
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 132
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_0

    .line 138
    const-class v1, Ljava/lang/String;

    .line 140
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_0

    .line 146
    const/4 v0, 0x1

    .line 147
    return v0

    .line 148
    :cond_0
    const/4 v0, 0x0

    .line 149
    return v0
.end method

.method private static final h2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "invalidateTopVisibleSplitAttributes"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Li4/b;->a:Li4/b;

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static synthetic i()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->N0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic i0()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->f2()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final i1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/w2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final i2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/z2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/z2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#isActivityEmbedded is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic j()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->p1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic j0(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->H2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final j1()Z
    .locals 7

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 3
    const-string v1, "getLayoutDirection"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getSplitType"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v0

    .line 16
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 18
    const-class v3, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 20
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 23
    move-result-object v3

    .line 24
    const-string v4, "setSplitType"

    .line 26
    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 29
    move-result-object v3

    .line 30
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 32
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 35
    move-result-object v5

    .line 36
    const-string v6, "setLayoutDirection"

    .line 38
    invoke-virtual {v2, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 41
    move-result-object v2

    .line 42
    sget-object v5, Li4/b;->a:Li4/b;

    .line 44
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    invoke-virtual {v5, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_0

    .line 53
    invoke-virtual {v5, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_0

    .line 59
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 62
    invoke-virtual {v5, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_0

    .line 68
    const-class v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 70
    invoke-virtual {v5, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_0

    .line 76
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v5, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_0

    .line 85
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v5, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_0

    .line 94
    const/4 v0, 0x1

    .line 95
    return v0

    .line 96
    :cond_0
    const/4 v0, 0x0

    .line 97
    return v0
.end method

.method private static final j2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroid/app/Activity;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "isActivityEmbedded"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 30
    invoke-virtual {v0, p0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public static synthetic k()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->d1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic k0(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->h2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final k1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/l2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitInfo.Token is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final k2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/e3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "DividerAttributes#isDraggingToFullscreenAllowed is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic l(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->j2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final l0()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->v0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 10
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/window/h;->c()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->o0()Z

    .line 24
    move-result v0

    .line 25
    return v0

    .line 26
    :cond_1
    const/4 v1, 0x2

    .line 27
    if-ne v0, v1, :cond_2

    .line 29
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->p0()Z

    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_2
    const/4 v1, 0x3

    .line 35
    const/4 v2, 0x5

    .line 36
    if-gt v1, v0, :cond_3

    .line 38
    if-ge v0, v2, :cond_3

    .line 40
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->q0()Z

    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_3
    if-ne v0, v2, :cond_4

    .line 47
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->r0()Z

    .line 50
    move-result v0

    .line 51
    return v0

    .line 52
    :cond_4
    const/4 v1, 0x6

    .line 53
    if-ne v0, v1, :cond_5

    .line 55
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->s0()Z

    .line 58
    move-result v0

    .line 59
    return v0

    .line 60
    :cond_5
    const/4 v1, 0x7

    .line 61
    if-ne v0, v1, :cond_6

    .line 63
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->t0()Z

    .line 66
    move-result v0

    .line 67
    return v0

    .line 68
    :cond_6
    const/16 v1, 0x8

    .line 70
    if-gt v1, v0, :cond_7

    .line 72
    const v1, 0x7fffffff

    .line 75
    if-gt v0, v1, :cond_7

    .line 77
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->t0()Z

    .line 80
    move-result v0

    .line 81
    return v0

    .line 82
    :cond_7
    :goto_0
    const/4 v0, 0x0

    .line 83
    return v0
.end method

.method private static final l1()Z
    .locals 4

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo$Token;

    .line 3
    const-class v1, Landroid/os/IBinder;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "createFromBinder"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Li4/b;->a:Li4/b;

    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    invoke-virtual {v2, v1, v0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    const/4 v0, 0x1

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private static final l2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/DividerAttributes;

    .line 3
    const-string v1, "isDraggingToFullscreenAllowed"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static synthetic m()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->z1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final m1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/f2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitInfo is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final m2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/r1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/r1;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "#pin(unPin)TopActivityStack is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic n(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->H1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final n0()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/y3;->a:Ljava/lang/ClassLoader;

    .line 3
    const-string v1, "androidx.window.extensions.embedding.ActivityEmbeddingComponent"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    const-string v1, "loadClass(...)"

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

.method private static final n1()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitInfo;

    .line 3
    const-string v1, "getPrimaryActivityStack"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getSecondaryActivityStack"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getSplitRatio"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v0

    .line 22
    sget-object v2, Li4/b;->a:Li4/b;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    const-class v4, Landroidx/window/extensions/embedding/ActivityStack;

    .line 35
    invoke-virtual {v2, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    const-class v1, Landroidx/window/extensions/embedding/ActivityStack;

    .line 52
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_0

    .line 67
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 69
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 75
    const/4 v0, 0x1

    .line 76
    return v0

    .line 77
    :cond_0
    const/4 v0, 0x0

    .line 78
    return v0
.end method

.method private static final n2(Landroidx/window/embedding/y3;)Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPinRule;

    .line 3
    const-string v1, "isSticky"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 13
    move-result-object v1

    .line 14
    const-class v2, Landroidx/window/extensions/embedding/SplitPinRule;

    .line 16
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 18
    filled-new-array {v3, v2}, [Ljava/lang/Class;

    .line 21
    move-result-object v2

    .line 22
    const-string v4, "pinTopActivityStack"

    .line 24
    invoke-virtual {v1, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    move-result-object v1

    .line 28
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 31
    move-result-object p0

    .line 32
    const-string v2, "unpinTopActivityStack"

    .line 34
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {p0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 41
    move-result-object p0

    .line 42
    sget-object v2, Li4/b;->a:Li4/b;

    .line 44
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_0

    .line 53
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 55
    invoke-virtual {v2, v0, v3}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 64
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_0

    .line 70
    invoke-virtual {v2, v1, v3}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_0

    .line 76
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v2, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_0

    .line 85
    const/4 p0, 0x1

    .line 86
    return p0

    .line 87
    :cond_0
    const/4 p0, 0x0

    .line 88
    return p0
.end method

.method public static synthetic o(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->x0(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final o1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/p1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPairRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final o2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/q3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/q3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "registerActivityStackCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic p()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->j1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final p1()Z
    .locals 4

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 3
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setSplitRatio"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 17
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 20
    move-result-object v2

    .line 21
    const-string v3, "setLayoutDirection"

    .line 23
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    move-result-object v0

    .line 27
    sget-object v2, Li4/b;->a:Li4/b;

    .line 29
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 38
    const-class v3, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 40
    invoke-virtual {v2, v1, v3}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 46
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 49
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_0

    .line 55
    const-class v1, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 57
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 63
    const/4 v0, 0x1

    .line 64
    return v0

    .line 65
    :cond_0
    const/4 v0, 0x0

    .line 66
    return v0
.end method

.method private static final p2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Ljava/util/concurrent/Executor;

    .line 7
    const-class v1, Landroidx/window/extensions/core/util/function/Consumer;

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "registerActivityStackCallback"

    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Li4/b;->a:Li4/b;

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public static synthetic q()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->f1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final q1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/n1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPairRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final q2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/e2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/e2;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "setActivityStackAttributesCalculator is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic r()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->z0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final r1()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/core/util/function/Predicate;

    .line 5
    const-class v2, Landroidx/window/extensions/core/util/function/Predicate;

    .line 7
    const-class v3, Landroidx/window/extensions/core/util/function/Predicate;

    .line 9
    filled-new-array {v1, v2, v3}, [Ljava/lang/Class;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 16
    move-result-object v1

    .line 17
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 19
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 22
    move-result-object v2

    .line 23
    const-string v3, "setDefaultSplitAttributes"

    .line 25
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 28
    move-result-object v2

    .line 29
    const-class v3, Ljava/lang/String;

    .line 31
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 34
    move-result-object v3

    .line 35
    const-string v4, "setTag"

    .line 37
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 40
    move-result-object v0

    .line 41
    sget-object v3, Li4/b;->a:Li4/b;

    .line 43
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v3, v1}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_0

    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 55
    invoke-virtual {v3, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_0

    .line 61
    const-class v1, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 63
    invoke-virtual {v3, v2, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 69
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 72
    invoke-virtual {v3, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_0

    .line 78
    const-class v1, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 80
    invoke-virtual {v3, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 86
    const/4 v0, 0x1

    .line 87
    return v0

    .line 88
    :cond_0
    const/4 v0, 0x0

    .line 89
    return v0
.end method

.method private static final r2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Landroidx/window/extensions/core/util/function/Function;

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "setActivityStackAttributesCalculator"

    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Li4/b;->a:Li4/b;

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static synthetic s(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->J1(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final s1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/u3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPairRule is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final s2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/t3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitAttributes#setAnimationParams is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic t()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->D1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final t1()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPairRule;

    .line 3
    const-string v1, "getFinishPrimaryWithSecondary"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "getFinishSecondaryWithPrimary"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "shouldClearTop"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v0

    .line 22
    sget-object v2, Li4/b;->a:Li4/b;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 35
    invoke-virtual {v2, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    invoke-virtual {v2, v3, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 56
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 59
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_0

    .line 65
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 67
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 73
    const/4 v0, 0x1

    .line 74
    return v0

    .line 75
    :cond_0
    const/4 v0, 0x0

    .line 76
    return v0
.end method

.method private static final t2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/embedding/AnimationParams;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setAnimationParams"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Li4/b;->a:Li4/b;

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 28
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method public static synthetic u()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->T0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final u1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/b2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPlaceholderRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final u2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/q2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "SplitAttributes#setDividerAttributes is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic v()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->t1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final v1()Z
    .locals 6

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 3
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setSplitRatio"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 17
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 20
    move-result-object v3

    .line 21
    const-string v4, "setLayoutDirection"

    .line 23
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 29
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 32
    move-result-object v4

    .line 33
    const-string v5, "setSticky"

    .line 35
    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 38
    move-result-object v4

    .line 39
    const-string v5, "setFinishPrimaryWithSecondary"

    .line 41
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v5, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    move-result-object v0

    .line 49
    sget-object v2, Li4/b;->a:Li4/b;

    .line 51
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 54
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 60
    const-class v5, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 62
    invoke-virtual {v2, v1, v5}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_0

    .line 68
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 71
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 77
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 79
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_0

    .line 85
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v2, v4}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_0

    .line 94
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 96
    invoke-virtual {v2, v4, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_0

    .line 102
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 105
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_0

    .line 111
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 113
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_0

    .line 119
    const/4 v0, 0x1

    .line 120
    return v0

    .line 121
    :cond_0
    const/4 v0, 0x0

    .line 122
    return v0
.end method

.method private static final v2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/embedding/DividerAttributes;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setDividerAttributes"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Li4/b;->a:Li4/b;

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 28
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method public static synthetic w(Landroidx/window/embedding/y3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/y3;->z2(Landroidx/window/embedding/y3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final w0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/s3;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/s3;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "WindowExtensions#getActivityEmbeddingComponent is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final w1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/h3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPlaceholderRule.Builder is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final w2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/d2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic x()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->n1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final x0(Landroidx/window/embedding/y3;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/y3;->d:Landroidx/window/f;

    .line 3
    invoke-virtual {v0}, Landroidx/window/f;->d()Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getActivityEmbeddingComponent"

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 17
    move-result-object p0

    .line 18
    sget-object v1, Li4/b;->a:Li4/b;

    .line 20
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 29
    invoke-virtual {v1, v0, p0}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 35
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method private static final x1()Z
    .locals 6

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 3
    const-class v1, Landroidx/window/extensions/core/util/function/Predicate;

    .line 5
    const-class v2, Landroidx/window/extensions/core/util/function/Predicate;

    .line 7
    const-class v3, Landroidx/window/extensions/core/util/function/Predicate;

    .line 9
    const-class v4, Landroid/content/Intent;

    .line 11
    filled-new-array {v4, v1, v2, v3}, [Ljava/lang/Class;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 18
    move-result-object v1

    .line 19
    const-class v2, Landroidx/window/extensions/embedding/SplitAttributes;

    .line 21
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 24
    move-result-object v2

    .line 25
    const-string v3, "setDefaultSplitAttributes"

    .line 27
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 33
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 36
    move-result-object v3

    .line 37
    const-string v4, "setFinishPrimaryWithPlaceholder"

    .line 39
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 42
    move-result-object v3

    .line 43
    const-class v4, Ljava/lang/String;

    .line 45
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 48
    move-result-object v4

    .line 49
    const-string v5, "setTag"

    .line 51
    invoke-virtual {v0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 54
    move-result-object v0

    .line 55
    sget-object v4, Li4/b;->a:Li4/b;

    .line 57
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v4, v1}, Li4/b;->e(Ljava/lang/reflect/Constructor;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_0

    .line 66
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 69
    invoke-virtual {v4, v2}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_0

    .line 75
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 77
    invoke-virtual {v4, v2, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 83
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 86
    invoke-virtual {v4, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_0

    .line 92
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 94
    invoke-virtual {v4, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_0

    .line 100
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v4, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_0

    .line 109
    const-class v1, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 111
    invoke-virtual {v4, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_0

    .line 117
    const/4 v0, 0x1

    .line 118
    return v0

    .line 119
    :cond_0
    const/4 v0, 0x0

    .line 120
    return v0
.end method

.method private static final x2()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "setDraggingToFullscreenAllowed"

    .line 11
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Li4/b;->a:Li4/b;

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const-class v2, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 28
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method public static synthetic y()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->B0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final y0()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/d3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "ActivityStack#getActivityToken is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final y1()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/f3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "Class SplitPlaceholderRule is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method private final y2()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/q1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/window/embedding/q1;-><init>(Landroidx/window/embedding/y3;)V

    .line 6
    const-string v1, "ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid"

    .line 8
    invoke-static {v1, v0}, Li4/b;->j(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public static synthetic z()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/window/embedding/y3;->B1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final z0()Z
    .locals 3

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/ActivityStack;

    .line 3
    const-string v1, "getActivityStackToken"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Li4/b;->a:Li4/b;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v1, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-class v2, Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 23
    invoke-virtual {v1, v0, v2}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method private static final z1()Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Landroidx/window/extensions/embedding/SplitPlaceholderRule;

    .line 3
    const-string v1, "getPlaceholderIntent"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v1

    .line 10
    const-string v3, "isSticky"

    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getFinishPrimaryWithSecondary"

    .line 18
    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object v0

    .line 22
    sget-object v2, Li4/b;->a:Li4/b;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v2, v1}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    const-class v4, Landroid/content/Intent;

    .line 35
    invoke-virtual {v2, v1, v4}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v2, v3}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 50
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 52
    invoke-virtual {v2, v3, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v2, v0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_0

    .line 67
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 69
    invoke-virtual {v2, v0, v1}, Li4/b;->c(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 75
    const/4 v0, 0x1

    .line 76
    return v0

    .line 77
    :cond_0
    const/4 v0, 0x0

    .line 78
    return v0
.end method

.method private static final z2(Landroidx/window/embedding/y3;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->n0()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Ljava/util/concurrent/Executor;

    .line 7
    const-class v1, Landroidx/window/extensions/core/util/function/Consumer;

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "setEmbeddedActivityWindowInfoCallback"

    .line 15
    invoke-virtual {p0, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Li4/b;->a:Li4/b;

    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0, p0}, Li4/b;->g(Ljava/lang/reflect/Method;)Z

    .line 27
    move-result p0

    .line 28
    return p0
.end method


# virtual methods
.method public final m0()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->l0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    :try_start_0
    iget-object v0, p0, Landroidx/window/embedding/y3;->c:Landroidx/window/extensions/WindowExtensions;

    .line 10
    invoke-interface {v0}, Landroidx/window/extensions/WindowExtensions;->getActivityEmbeddingComponent()Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;

    .line 13
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :catch_0
    :cond_0
    return-object v1
.end method

.method public final o0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/y3;->A2()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->i2()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->C2()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->e2()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->W1()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->G0()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->C0()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    invoke-direct {p0}, Landroidx/window/embedding/y3;->m1()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    invoke-direct {p0}, Landroidx/window/embedding/y3;->s1()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    invoke-direct {p0}, Landroidx/window/embedding/y3;->o1()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    invoke-direct {p0}, Landroidx/window/embedding/y3;->y1()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 67
    invoke-direct {p0}, Landroidx/window/embedding/y3;->u1()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 73
    const/4 v0, 0x1

    .line 74
    return v0

    .line 75
    :cond_0
    const/4 v0, 0x0

    .line 76
    return v0
.end method

.method public final p0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->o0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->E2()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->I1()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->G2()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->a2()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->U1()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->O1()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    invoke-direct {p0}, Landroidx/window/embedding/y3;->E0()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    invoke-direct {p0}, Landroidx/window/embedding/y3;->c1()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    invoke-direct {p0}, Landroidx/window/embedding/y3;->i1()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    invoke-direct {p0}, Landroidx/window/embedding/y3;->g1()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 67
    invoke-direct {p0}, Landroidx/window/embedding/y3;->A1()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 73
    invoke-direct {p0}, Landroidx/window/embedding/y3;->q1()Z

    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_0

    .line 79
    invoke-direct {p0}, Landroidx/window/embedding/y3;->w1()Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_0

    .line 85
    const/4 v0, 0x1

    .line 86
    return v0

    .line 87
    :cond_0
    const/4 v0, 0x0

    .line 88
    return v0
.end method

.method public final q0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->p0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->g2()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->O2()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->I2()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public final r0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->q0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->y0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->o2()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->K2()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->m2()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->Q2()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->c2()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    invoke-direct {p0}, Landroidx/window/embedding/y3;->Q0()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    invoke-direct {p0}, Landroidx/window/embedding/y3;->O0()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    invoke-direct {p0}, Landroidx/window/embedding/y3;->C1()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    invoke-direct {p0}, Landroidx/window/embedding/y3;->k1()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 67
    const/4 v0, 0x1

    .line 68
    return v0

    .line 69
    :cond_0
    const/4 v0, 0x0

    .line 70
    return v0
.end method

.method public final s0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->r0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->S1()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->y2()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->G1()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->Q1()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->u2()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->a1()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    invoke-direct {p0}, Landroidx/window/embedding/y3;->Y0()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    invoke-direct {p0}, Landroidx/window/embedding/y3;->W0()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 55
    const/4 v0, 0x1

    .line 56
    return v0

    .line 57
    :cond_0
    const/4 v0, 0x0

    .line 58
    return v0
.end method

.method public final t0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/window/embedding/y3;->M1()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/window/embedding/y3;->s2()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/window/embedding/y3;->k2()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-direct {p0}, Landroidx/window/embedding/y3;->w2()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-direct {p0}, Landroidx/window/embedding/y3;->U0()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-direct {p0}, Landroidx/window/embedding/y3;->S0()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    const/4 v0, 0x1

    .line 44
    return v0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    return v0
.end method

.method public final u0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/embedding/y3;->t0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final v0()Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/y3;->d:Landroidx/window/f;

    .line 3
    invoke-virtual {v0}, Landroidx/window/f;->i()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/window/embedding/y3;->w0()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

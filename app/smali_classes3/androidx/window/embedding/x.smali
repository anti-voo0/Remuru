.class public final Landroidx/window/embedding/x;
.super Ljava/lang/Object;
.source "EmbeddingAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/x$a;,
        Landroidx/window/embedding/x$b;,
        Landroidx/window/embedding/x$c;,
        Landroidx/window/embedding/x$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEmbeddingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,846:1\n1557#2:847\n1628#2,3:848\n1557#2:851\n1628#2,3:852\n1557#2:855\n1628#2,3:856\n1755#2,3:859\n1755#2,3:862\n1755#2,3:865\n1755#2,3:868\n1755#2,3:871\n1755#2,3:874\n*S KotlinDebug\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n*L\n92#1:847\n92#1:848,3\n122#1:851\n122#1:852,3\n485#1:855\n485#1:856,3\n259#1:859,3\n265#1:862,3\n420#1:865,3\n424#1:868,3\n467#1:871,3\n471#1:874,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0000\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004vrnkB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\u0010\u001a\u0006\u0012\u0002\u0008\u00030\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00192\n\u0010\u0010\u001a\u0006\u0012\u0002\u0008\u00030\u000fH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001d2\n\u0010\u0010\u001a\u0006\u0012\u0002\u0008\u00030\u000fH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0003\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010.\u001a\u00020(2\u0006\u0010-\u001a\u00020*H\u0003\u00a2\u0006\u0004\u0008.\u0010/J!\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u0008002\u000c\u00101\u001a\u0008\u0012\u0004\u0012\u00020\u000600\u00a2\u0006\u0004\u00082\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0000\u00a2\u0006\u0004\u00087\u00108J#\u0010:\u001a\u0008\u0012\u0004\u0012\u000206002\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u00020400H\u0000\u00a2\u0006\u0004\u0008:\u00103J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0000\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0001\u00a2\u0006\u0004\u0008C\u0010DJ-\u0010J\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020;0H2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020=0E\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010M\u001a\u00020F2\u0006\u0010L\u001a\u00020IH\u0007\u00a2\u0006\u0004\u0008M\u0010NJ\u001d\u0010R\u001a\u00020Q2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020O\u00a2\u0006\u0004\u0008R\u0010SJ\u0015\u0010T\u001a\u00020;2\u0006\u0010<\u001a\u00020=\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010W\u001a\u00020VH\u0000\u00a2\u0006\u0004\u0008W\u0010XJ\u0015\u0010[\u001a\u00020*2\u0006\u0010Z\u001a\u00020Y\u00a2\u0006\u0004\u0008[\u0010\\J)\u0010a\u001a\u0008\u0012\u0004\u0012\u00020`0]2\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010_\u001a\u0008\u0012\u0004\u0012\u00020^0]\u00a2\u0006\u0004\u0008a\u0010bJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010d\u001a\u00020cH\u0007\u00a2\u0006\u0004\u0008f\u0010gJ\u0019\u0010i\u001a\u00020c2\u0008\u0010h\u001a\u0004\u0018\u00010eH\u0007\u00a2\u0006\u0004\u0008i\u0010jR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0018\u0010p\u001a\u00060mR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u0018\u0010t\u001a\u00060qR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\u0018\u0010x\u001a\u00060uR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR-\u0010\u0082\u0001\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u001a\n\u0004\u0008z\u0010{\u0012\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u001a\u0004\u0008|\u0010}\"\u0004\u0008~\u0010\u007fR\u0017\u0010\u0085\u0001\u001a\u00020*8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u00a8\u0006\u0087\u0001"
    }
    d2 = {
        "Landroidx/window/embedding/x;",
        "",
        "Landroidx/window/core/k;",
        "predicateAdapter",
        "<init>",
        "(Landroidx/window/core/k;)V",
        "Landroidx/window/extensions/embedding/SplitInfo;",
        "splitInfo",
        "Landroidx/window/embedding/f4;",
        "s",
        "(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/embedding/h4;",
        "rule",
        "Ljava/lang/Class;",
        "predicateClass",
        "Landroidx/window/extensions/embedding/SplitPairRule;",
        "G",
        "(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;",
        "Landroidx/window/embedding/z3$d;",
        "splitType",
        "Landroidx/window/extensions/embedding/SplitAttributes$SplitType;",
        "Q",
        "(Landroidx/window/embedding/z3$d;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;",
        "Landroidx/window/embedding/j4;",
        "Landroidx/window/extensions/embedding/SplitPlaceholderRule;",
        "M",
        "(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;",
        "Landroidx/window/embedding/g;",
        "Landroidx/window/extensions/embedding/ActivityRule;",
        "z",
        "(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;",
        "Landroidx/window/embedding/e0;",
        "animationBackground",
        "Landroidx/window/extensions/embedding/AnimationBackground;",
        "U",
        "(Landroidx/window/embedding/e0;)Landroidx/window/extensions/embedding/AnimationBackground;",
        "R",
        "(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/embedding/e0;",
        "Landroidx/window/embedding/f0$a;",
        "animationSpec",
        "",
        "V",
        "(Landroidx/window/embedding/f0$a;)I",
        "animationResId",
        "S",
        "(I)Landroidx/window/embedding/f0$a;",
        "",
        "splitInfoList",
        "t",
        "(Ljava/util/List;)Ljava/util/List;",
        "Landroidx/window/extensions/embedding/ActivityStack;",
        "activityStack",
        "Landroidx/window/embedding/h;",
        "v",
        "(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;",
        "activityStacks",
        "y",
        "Landroidx/window/extensions/embedding/SplitAttributes;",
        "splitAttributes",
        "Landroidx/window/embedding/z3;",
        "x",
        "(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;",
        "Landroidx/window/extensions/embedding/ParentContainerInfo;",
        "parentContainerInfo",
        "Landroidx/window/embedding/k1;",
        "w",
        "(Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/embedding/k1;",
        "Lkotlin/Function1;",
        "Landroidx/window/embedding/b4;",
        "calculator",
        "Landroidx/window/reflection/JFunction2;",
        "Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;",
        "E",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/window/reflection/JFunction2;",
        "params",
        "r",
        "(Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/embedding/b4;",
        "Landroidx/window/embedding/i4;",
        "splitPinRule",
        "Landroidx/window/extensions/embedding/SplitPinRule;",
        "K",
        "(Landroid/content/Context;Landroidx/window/embedding/i4;)Landroidx/window/extensions/embedding/SplitPinRule;",
        "D",
        "(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;",
        "Landroidx/window/extensions/embedding/WindowAttributes;",
        "X",
        "()Landroidx/window/extensions/embedding/WindowAttributes;",
        "Landroidx/window/embedding/k4$d;",
        "behavior",
        "C",
        "(Landroidx/window/embedding/k4$d;)I",
        "",
        "Landroidx/window/embedding/t0;",
        "rules",
        "Landroidx/window/extensions/embedding/EmbeddingRule;",
        "u",
        "(Landroid/content/Context;Ljava/util/Set;)Ljava/util/Set;",
        "Landroidx/window/embedding/l;",
        "dividerAttributes",
        "Landroidx/window/extensions/embedding/DividerAttributes;",
        "W",
        "(Landroidx/window/embedding/l;)Landroidx/window/extensions/embedding/DividerAttributes;",
        "oemDividerAttributes",
        "T",
        "(Landroidx/window/extensions/embedding/DividerAttributes;)Landroidx/window/embedding/l;",
        "a",
        "Landroidx/window/core/k;",
        "Landroidx/window/embedding/x$b;",
        "b",
        "Landroidx/window/embedding/x$b;",
        "api1Impl",
        "Landroidx/window/embedding/x$c;",
        "c",
        "Landroidx/window/embedding/x$c;",
        "api2Impl",
        "Landroidx/window/embedding/x$d;",
        "d",
        "Landroidx/window/embedding/x$d;",
        "api3Impl",
        "Landroidx/window/embedding/r0;",
        "e",
        "Landroidx/window/embedding/r0;",
        "n",
        "()Landroidx/window/embedding/r0;",
        "q",
        "(Landroidx/window/embedding/r0;)V",
        "o",
        "()V",
        "embeddingConfiguration",
        "p",
        "()I",
        "extensionVersion",
        "f",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEmbeddingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,846:1\n1557#2:847\n1628#2,3:848\n1557#2:851\n1628#2,3:852\n1557#2:855\n1628#2,3:856\n1755#2,3:859\n1755#2,3:862\n1755#2,3:865\n1755#2,3:868\n1755#2,3:871\n1755#2,3:874\n*S KotlinDebug\n*F\n+ 1 EmbeddingAdapter.kt\nandroidx/window/embedding/EmbeddingAdapter\n*L\n92#1:847\n92#1:848,3\n122#1:851\n122#1:852,3\n485#1:855\n485#1:856,3\n259#1:859,3\n265#1:862,3\n420#1:865,3\n424#1:868,3\n467#1:871,3\n471#1:874,3\n*E\n"
    }
.end annotation


# static fields
.field public static final f:Landroidx/window/embedding/x$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static final h:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Landroid/os/Binder;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/window/core/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/embedding/x$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/embedding/x$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/window/embedding/x$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/window/embedding/r0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/x$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 8
    const-class v0, Landroidx/window/embedding/x;

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lkotlin/jvm/internal/ClassReference;

    .line 16
    invoke-virtual {v0}, Lkotlin/jvm/internal/ClassReference;->V()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Landroidx/window/embedding/x;->g:Ljava/lang/String;

    .line 22
    const-string v0, "ae-gen:"

    .line 24
    sput-object v0, Landroidx/window/embedding/x;->h:Ljava/lang/String;

    .line 26
    new-instance v0, Landroid/os/Binder;

    .line 28
    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

    .line 31
    sput-object v0, Landroidx/window/embedding/x;->i:Landroid/os/Binder;

    .line 33
    return-void
.end method

.method public constructor <init>(Landroidx/window/core/k;)V
    .locals 1
    .param p1    # Landroidx/window/core/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "predicateAdapter"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/window/embedding/x;->a:Landroidx/window/core/k;

    .line 11
    new-instance v0, Landroidx/window/embedding/x$b;

    .line 13
    invoke-direct {v0, p0, p1}, Landroidx/window/embedding/x$b;-><init>(Landroidx/window/embedding/x;Landroidx/window/core/k;)V

    .line 16
    iput-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 18
    new-instance p1, Landroidx/window/embedding/x$c;

    .line 20
    invoke-direct {p1, p0}, Landroidx/window/embedding/x$c;-><init>(Landroidx/window/embedding/x;)V

    .line 23
    iput-object p1, p0, Landroidx/window/embedding/x;->c:Landroidx/window/embedding/x$c;

    .line 25
    new-instance p1, Landroidx/window/embedding/x$d;

    .line 27
    invoke-direct {p1, p0}, Landroidx/window/embedding/x$d;-><init>(Landroidx/window/embedding/x;)V

    .line 30
    iput-object p1, p0, Landroidx/window/embedding/x;->d:Landroidx/window/embedding/x$d;

    .line 32
    return-void
.end method

.method private static final A(Landroidx/window/embedding/g;Landroid/app/Activity;)Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/g;->c()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/f;

    .line 43
    invoke-virtual {v0, p1}, Landroidx/window/embedding/f;->d(Landroid/app/Activity;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    return v1
.end method

.method private static final B(Landroidx/window/embedding/g;Landroid/content/Intent;)Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "intent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/g;->c()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/f;

    .line 43
    invoke-virtual {v0, p1}, Landroidx/window/embedding/f;->e(Landroid/content/Intent;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    return v1
.end method

.method private static final F(Landroidx/window/embedding/x;Lkotlin/jvm/functions/Function1;Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/extensions/embedding/SplitAttributes;
    .locals 1

    .prologue
    .line 1
    const-string v0, "oemParams"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p2}, Landroidx/window/embedding/x;->r(Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/embedding/b4;

    .line 9
    move-result-object p2

    .line 10
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/window/embedding/z3;

    .line 16
    invoke-virtual {p0, p1}, Landroidx/window/embedding/x;->D(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private final G(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/window/embedding/h4;",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroidx/window/extensions/embedding/SplitPairRule;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 10
    invoke-virtual {v0, p1, p2, p3}, Landroidx/window/embedding/x$b;->y(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p3, Landroidx/window/embedding/s;

    .line 17
    invoke-direct {p3, p2}, Landroidx/window/embedding/s;-><init>(Landroidx/window/embedding/h4;)V

    .line 20
    new-instance v0, Landroidx/window/embedding/t;

    .line 22
    invoke-direct {v0, p2}, Landroidx/window/embedding/t;-><init>(Landroidx/window/embedding/h4;)V

    .line 25
    new-instance v1, Landroidx/window/embedding/u;

    .line 27
    invoke-direct {v1, p2, p1}, Landroidx/window/embedding/u;-><init>(Landroidx/window/embedding/h4;Landroid/content/Context;)V

    .line 30
    invoke-virtual {p2}, Landroidx/window/embedding/t0;->a()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 36
    check-cast p3, Landroidx/window/extensions/core/util/function/Predicate;

    .line 38
    check-cast v0, Landroidx/window/extensions/core/util/function/Predicate;

    .line 40
    check-cast v1, Landroidx/window/extensions/core/util/function/Predicate;

    .line 42
    invoke-direct {v2, p3, v0, v1}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;-><init>(Landroidx/window/extensions/core/util/function/Predicate;Landroidx/window/extensions/core/util/function/Predicate;Landroidx/window/extensions/core/util/function/Predicate;)V

    .line 45
    invoke-virtual {p2}, Landroidx/window/embedding/k4;->e()Landroidx/window/embedding/z3;

    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p0, p3}, Landroidx/window/embedding/x;->D(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {v2, p3}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->setDefaultSplitAttributes(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p2}, Landroidx/window/embedding/h4;->m()Landroidx/window/embedding/k4$d;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0, v0}, Landroidx/window/embedding/x;->C(Landroidx/window/embedding/k4$d;)I

    .line 64
    move-result v0

    .line 65
    invoke-virtual {p3, v0}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->setFinishPrimaryWithSecondary(I)Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p2}, Landroidx/window/embedding/h4;->n()Landroidx/window/embedding/k4$d;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, v0}, Landroidx/window/embedding/x;->C(Landroidx/window/embedding/k4$d;)I

    .line 76
    move-result v0

    .line 77
    invoke-virtual {p3, v0}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->setFinishSecondaryWithPrimary(I)Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 80
    move-result-object p3

    .line 81
    invoke-virtual {p2}, Landroidx/window/embedding/h4;->k()Z

    .line 84
    move-result v0

    .line 85
    invoke-virtual {p3, v0}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->setShouldClearTop(Z)Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 88
    move-result-object p3

    .line 89
    const-string v0, "setShouldClearTop(...)"

    .line 91
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    if-nez p1, :cond_1

    .line 96
    sget-object p1, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 98
    invoke-virtual {p1, p2}, Landroidx/window/embedding/x$a;->a(Landroidx/window/embedding/t0;)Ljava/lang/String;

    .line 101
    move-result-object p1

    .line 102
    :cond_1
    invoke-virtual {p3, p1}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->setTag(Ljava/lang/String;)Landroidx/window/extensions/embedding/SplitPairRule$Builder;

    .line 105
    invoke-virtual {p3}, Landroidx/window/extensions/embedding/SplitPairRule$Builder;->build()Landroidx/window/extensions/embedding/SplitPairRule;

    .line 108
    move-result-object p1

    .line 109
    const-string p2, "build(...)"

    .line 111
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    return-object p1
.end method

.method private static final H(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z
    .locals 5

    .prologue
    .line 1
    const-string v0, "activitiesPair"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/h4;->l()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/g4;

    .line 43
    iget-object v2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 45
    const-string v3, "first"

    .line 47
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    check-cast v2, Landroid/app/Activity;

    .line 52
    iget-object v3, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 54
    const-string v4, "second"

    .line 56
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    check-cast v3, Landroid/app/Activity;

    .line 61
    invoke-virtual {v0, v2, v3}, Landroidx/window/embedding/g4;->e(Landroid/app/Activity;Landroid/app/Activity;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_1

    .line 67
    const/4 p0, 0x1

    .line 68
    return p0

    .line 69
    :cond_2
    return v1
.end method

.method private static final I(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z
    .locals 5

    .prologue
    .line 1
    const-string v0, "activityIntentPair"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/h4;->l()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/g4;

    .line 43
    iget-object v2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 45
    const-string v3, "first"

    .line 47
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    check-cast v2, Landroid/app/Activity;

    .line 52
    iget-object v3, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 54
    const-string v4, "second"

    .line 56
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    check-cast v3, Landroid/content/Intent;

    .line 61
    invoke-virtual {v0, v2, v3}, Landroidx/window/embedding/g4;->d(Landroid/app/Activity;Landroid/content/Intent;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_1

    .line 67
    const/4 p0, 0x1

    .line 68
    return p0

    .line 69
    :cond_2
    return v1
.end method

.method private static final J(Landroidx/window/embedding/h4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "windowMetrics"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/window/embedding/k4;->c(Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final L(Landroidx/window/embedding/i4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "windowMetrics"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/window/embedding/k4;->c(Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final M(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/window/embedding/j4;",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroidx/window/extensions/embedding/SplitPlaceholderRule;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 10
    invoke-virtual {v0, p1, p2, p3}, Landroidx/window/embedding/x$b;->z(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p3, Landroidx/window/embedding/p;

    .line 17
    invoke-direct {p3, p2}, Landroidx/window/embedding/p;-><init>(Landroidx/window/embedding/j4;)V

    .line 20
    new-instance v0, Landroidx/window/embedding/q;

    .line 22
    invoke-direct {v0, p2}, Landroidx/window/embedding/q;-><init>(Landroidx/window/embedding/j4;)V

    .line 25
    new-instance v1, Landroidx/window/embedding/r;

    .line 27
    invoke-direct {v1, p2, p1}, Landroidx/window/embedding/r;-><init>(Landroidx/window/embedding/j4;Landroid/content/Context;)V

    .line 30
    invoke-virtual {p2}, Landroidx/window/embedding/t0;->a()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 36
    invoke-virtual {p2}, Landroidx/window/embedding/j4;->m()Landroid/content/Intent;

    .line 39
    move-result-object v3

    .line 40
    check-cast p3, Landroidx/window/extensions/core/util/function/Predicate;

    .line 42
    check-cast v0, Landroidx/window/extensions/core/util/function/Predicate;

    .line 44
    check-cast v1, Landroidx/window/extensions/core/util/function/Predicate;

    .line 46
    invoke-direct {v2, v3, p3, v0, v1}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;-><init>(Landroid/content/Intent;Landroidx/window/extensions/core/util/function/Predicate;Landroidx/window/extensions/core/util/function/Predicate;Landroidx/window/extensions/core/util/function/Predicate;)V

    .line 49
    invoke-virtual {p2}, Landroidx/window/embedding/j4;->n()Z

    .line 52
    move-result p3

    .line 53
    invoke-virtual {v2, p3}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;->setSticky(Z)Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p2}, Landroidx/window/embedding/k4;->e()Landroidx/window/embedding/z3;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0, v0}, Landroidx/window/embedding/x;->D(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p3, v0}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;->setDefaultSplitAttributes(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p2}, Landroidx/window/embedding/j4;->l()Landroidx/window/embedding/k4$d;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, v0}, Landroidx/window/embedding/x;->C(Landroidx/window/embedding/k4$d;)I

    .line 76
    move-result v0

    .line 77
    invoke-virtual {p3, v0}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;->setFinishPrimaryWithPlaceholder(I)Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 80
    move-result-object p3

    .line 81
    const-string v0, "setFinishPrimaryWithPlaceholder(...)"

    .line 83
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    if-nez p1, :cond_1

    .line 88
    sget-object p1, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 90
    invoke-virtual {p1, p2}, Landroidx/window/embedding/x$a;->a(Landroidx/window/embedding/t0;)Ljava/lang/String;

    .line 93
    move-result-object p1

    .line 94
    :cond_1
    invoke-virtual {p3, p1}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;->setTag(Ljava/lang/String;)Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;

    .line 97
    invoke-virtual {p3}, Landroidx/window/extensions/embedding/SplitPlaceholderRule$Builder;->build()Landroidx/window/extensions/embedding/SplitPlaceholderRule;

    .line 100
    move-result-object p1

    .line 101
    const-string p2, "build(...)"

    .line 103
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    return-object p1
.end method

.method private static final N(Landroidx/window/embedding/j4;Landroid/app/Activity;)Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/j4;->k()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/f;

    .line 43
    invoke-virtual {v0, p1}, Landroidx/window/embedding/f;->d(Landroid/app/Activity;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    return v1
.end method

.method private static final O(Landroidx/window/embedding/j4;Landroid/content/Intent;)Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "intent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/window/embedding/j4;->k()Ljava/util/Set;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    instance-of v0, p0, Ljava/util/Collection;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/Collection;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroidx/window/embedding/f;

    .line 43
    invoke-virtual {v0, p1}, Landroidx/window/embedding/f;->e(Landroid/content/Intent;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    return v1
.end method

.method private static final P(Landroidx/window/embedding/j4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "windowMetrics"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/window/embedding/k4;->c(Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final Q(Landroidx/window/embedding/z3$d;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-lt v0, v1, :cond_3

    .line 8
    sget-object v0, Landroidx/window/embedding/z3$d;->f:Landroidx/window/embedding/z3$d;

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    new-instance p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$HingeSplitType;

    .line 18
    sget-object v0, Landroidx/window/embedding/z3$d;->e:Landroidx/window/embedding/z3$d;

    .line 20
    invoke-direct {p0, v0}, Landroidx/window/embedding/x;->Q(Landroidx/window/embedding/z3$d;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p1, v0}, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$HingeSplitType;-><init>(Landroidx/window/extensions/embedding/SplitAttributes$SplitType;)V

    .line 27
    check-cast p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 29
    return-object p1

    .line 30
    :cond_0
    sget-object v0, Landroidx/window/embedding/z3$d;->d:Landroidx/window/embedding/z3$d;

    .line 32
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    new-instance p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$ExpandContainersSplitType;

    .line 40
    invoke-direct {p1}, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$ExpandContainersSplitType;-><init>()V

    .line 43
    check-cast p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 45
    return-object p1

    .line 46
    :cond_1
    invoke-virtual {p1}, Landroidx/window/embedding/z3$d;->b()F

    .line 49
    move-result v0

    .line 50
    float-to-double v1, v0

    .line 51
    const-wide/16 v3, 0x0

    .line 53
    cmpl-double v3, v1, v3

    .line 55
    if-lez v3, :cond_2

    .line 57
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 59
    cmpg-double v1, v1, v3

    .line 61
    if-gez v1, :cond_2

    .line 63
    new-instance p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 65
    invoke-direct {p1, v0}, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;-><init>(F)V

    .line 68
    check-cast p1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 70
    return-object p1

    .line 71
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    const-string v2, "Unsupported SplitType: "

    .line 77
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v2, " with value: "

    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {p1}, Landroidx/window/embedding/z3$d;->b()F

    .line 91
    move-result p1

    .line 92
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object p1

    .line 99
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    throw v0

    .line 103
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 105
    const-string v0, "Failed requirement."

    .line 107
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 110
    throw p1
.end method

.method private final R(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/embedding/e0;
    .locals 2
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    instance-of v0, p1, Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    sget-object v0, Landroidx/window/embedding/e0;->a:Landroidx/window/embedding/e0$b;

    .line 17
    check-cast p1, Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;

    .line 19
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;->getColor()I

    .line 22
    move-result p1

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    new-instance v0, Landroidx/window/embedding/e0$a;

    .line 28
    invoke-direct {v0, p1}, Landroidx/window/embedding/e0$a;-><init>(I)V

    .line 31
    return-object v0

    .line 32
    :cond_0
    sget-object p1, Landroidx/window/embedding/e0;->b:Landroidx/window/embedding/e0;

    .line 34
    return-object p1
.end method

.method private final S(I)Landroidx/window/embedding/f0$a;
    .locals 2
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    if-nez p1, :cond_0

    .line 13
    sget-object p1, Landroidx/window/embedding/f0$a;->d:Landroidx/window/embedding/f0$a;

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Landroidx/window/embedding/f0$a;->c:Landroidx/window/embedding/f0$a;

    .line 18
    return-object p1
.end method

.method private final U(Landroidx/window/embedding/e0;)Landroidx/window/extensions/embedding/AnimationBackground;
    .locals 2
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    instance-of v0, p1, Landroidx/window/embedding/e0$a;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    check-cast p1, Landroidx/window/embedding/e0$a;

    .line 17
    invoke-virtual {p1}, Landroidx/window/embedding/e0$a;->b()I

    .line 20
    move-result p1

    .line 21
    invoke-static {p1}, Landroidx/window/extensions/embedding/AnimationBackground;->createColorBackground(I)Landroidx/window/extensions/embedding/AnimationBackground$ColorBackground;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 28
    check-cast p1, Landroidx/window/extensions/embedding/AnimationBackground;

    .line 30
    return-object p1

    .line 31
    :cond_0
    sget-object p1, Landroidx/window/extensions/embedding/AnimationBackground;->ANIMATION_BACKGROUND_DEFAULT:Landroidx/window/extensions/embedding/AnimationBackground;

    .line 33
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    return-object p1
.end method

.method private final V(Landroidx/window/embedding/f0$a;)I
    .locals 2
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    sget-object v0, Landroidx/window/embedding/f0$a;->d:Landroidx/window/embedding/f0$a;

    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, -0x1

    .line 22
    return p1
.end method

.method public static synthetic a(Landroidx/window/embedding/j4;Landroid/app/Activity;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->N(Landroidx/window/embedding/j4;Landroid/app/Activity;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Landroidx/window/embedding/g;Landroid/content/Intent;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->B(Landroidx/window/embedding/g;Landroid/content/Intent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/window/embedding/j4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/embedding/x;->P(Landroidx/window/embedding/j4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroidx/window/embedding/g;Landroid/app/Activity;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->A(Landroidx/window/embedding/g;Landroid/app/Activity;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->I(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->H(Landroidx/window/embedding/h4;Landroid/util/Pair;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Landroidx/window/embedding/h4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/embedding/x;->J(Landroidx/window/embedding/h4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(Landroidx/window/embedding/j4;Landroid/content/Intent;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/x;->O(Landroidx/window/embedding/j4;Landroid/content/Intent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Landroidx/window/embedding/x;Lkotlin/jvm/functions/Function1;Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/extensions/embedding/SplitAttributes;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/embedding/x;->F(Landroidx/window/embedding/x;Lkotlin/jvm/functions/Function1;Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/window/embedding/i4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/embedding/x;->L(Landroidx/window/embedding/i4;Landroid/content/Context;Landroid/view/WindowMetrics;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(Landroidx/window/embedding/x;)Landroidx/window/embedding/x$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 3
    return-object p0
.end method

.method public static final synthetic l()Landroid/os/Binder;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/x;->i:Landroid/os/Binder;

    .line 3
    return-object v0
.end method

.method public static final synthetic m()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/x;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public static synthetic o()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final p()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/window/h;->c()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method private final s(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/window/embedding/x$b;->s(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 v1, 0x2

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    iget-object v0, p0, Landroidx/window/embedding/x;->c:Landroidx/window/embedding/x$c;

    .line 20
    invoke-virtual {v0, p1}, Landroidx/window/embedding/x$c;->a(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    const/4 v1, 0x3

    .line 26
    if-gt v1, v0, :cond_2

    .line 28
    const/4 v1, 0x5

    .line 29
    if-ge v0, v1, :cond_2

    .line 31
    iget-object v0, p0, Landroidx/window/embedding/x;->d:Landroidx/window/embedding/x$d;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/window/embedding/x$d;->a(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_2
    new-instance v0, Landroidx/window/embedding/f4;

    .line 40
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getPrimaryActivityStack()Landroidx/window/extensions/embedding/ActivityStack;

    .line 43
    move-result-object v1

    .line 44
    const-string v2, "getPrimaryActivityStack(...)"

    .line 46
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    invoke-virtual {p0, v1}, Landroidx/window/embedding/x;->v(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getSecondaryActivityStack()Landroidx/window/extensions/embedding/ActivityStack;

    .line 56
    move-result-object v2

    .line 57
    const-string v3, "getSecondaryActivityStack(...)"

    .line 59
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    invoke-virtual {p0, v2}, Landroidx/window/embedding/x;->v(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getSplitAttributes()Landroidx/window/extensions/embedding/SplitAttributes;

    .line 69
    move-result-object v3

    .line 70
    const-string v4, "getSplitAttributes(...)"

    .line 72
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    invoke-virtual {p0, v3}, Landroidx/window/embedding/x;->x(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitInfo;->getSplitInfoToken()Landroidx/window/extensions/embedding/SplitInfo$Token;

    .line 82
    move-result-object p1

    .line 83
    const-string v4, "getSplitInfoToken(...)"

    .line 85
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/window/embedding/f4;-><init>(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;Landroidx/window/extensions/embedding/SplitInfo$Token;)V

    .line 91
    return-object v0
.end method

.method private final z(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/window/embedding/g;",
            "Ljava/lang/Class<",
            "*>;)",
            "Landroidx/window/extensions/embedding/ActivityRule;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 10
    invoke-virtual {v0, p1, p2}, Landroidx/window/embedding/x$b;->q(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p2, Landroidx/window/embedding/v;

    .line 17
    invoke-direct {p2, p1}, Landroidx/window/embedding/v;-><init>(Landroidx/window/embedding/g;)V

    .line 20
    new-instance v0, Landroidx/window/embedding/w;

    .line 22
    invoke-direct {v0, p1}, Landroidx/window/embedding/w;-><init>(Landroidx/window/embedding/g;)V

    .line 25
    new-instance v1, Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 27
    check-cast p2, Landroidx/window/extensions/core/util/function/Predicate;

    .line 29
    check-cast v0, Landroidx/window/extensions/core/util/function/Predicate;

    .line 31
    invoke-direct {v1, p2, v0}, Landroidx/window/extensions/embedding/ActivityRule$Builder;-><init>(Landroidx/window/extensions/core/util/function/Predicate;Landroidx/window/extensions/core/util/function/Predicate;)V

    .line 34
    invoke-virtual {p1}, Landroidx/window/embedding/g;->b()Z

    .line 37
    move-result p2

    .line 38
    invoke-virtual {v1, p2}, Landroidx/window/extensions/embedding/ActivityRule$Builder;->setShouldAlwaysExpand(Z)Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 41
    move-result-object p2

    .line 42
    const-string v0, "setShouldAlwaysExpand(...)"

    .line 44
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    invoke-virtual {p1}, Landroidx/window/embedding/t0;->a()Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_1

    .line 53
    sget-object v0, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 55
    invoke-virtual {v0, p1}, Landroidx/window/embedding/x$a;->a(Landroidx/window/embedding/t0;)Ljava/lang/String;

    .line 58
    move-result-object v0

    .line 59
    :cond_1
    invoke-virtual {p2, v0}, Landroidx/window/extensions/embedding/ActivityRule$Builder;->setTag(Ljava/lang/String;)Landroidx/window/extensions/embedding/ActivityRule$Builder;

    .line 62
    invoke-virtual {p2}, Landroidx/window/extensions/embedding/ActivityRule$Builder;->build()Landroidx/window/extensions/embedding/ActivityRule;

    .line 65
    move-result-object p1

    .line 66
    const-string p2, "build(...)"

    .line 68
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    return-object p1
.end method


# virtual methods
.method public final C(Landroidx/window/embedding/k4$d;)I
    .locals 3
    .param p1    # Landroidx/window/embedding/k4$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "behavior"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/embedding/k4$d;->d:Landroidx/window/embedding/k4$d;

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    sget-object v0, Landroidx/window/embedding/k4$d;->e:Landroidx/window/embedding/k4$d;

    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    sget-object v0, Landroidx/window/embedding/k4$d;->f:Landroidx/window/embedding/k4$d;

    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 34
    const/4 p1, 0x2

    .line 35
    return p1

    .line 36
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, "Unknown finish behavior:"

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0
.end method

.method public final D(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;
    .locals 4
    .param p1    # Landroidx/window/embedding/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitAttributes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-lt v0, v1, :cond_9

    .line 13
    new-instance v0, Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 15
    invoke-direct {v0}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;-><init>()V

    .line 18
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->e()Landroidx/window/embedding/z3$d;

    .line 21
    move-result-object v1

    .line 22
    invoke-direct {p0, v1}, Landroidx/window/embedding/x;->Q(Landroidx/window/embedding/z3$d;)Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setSplitType(Landroidx/window/extensions/embedding/SplitAttributes$SplitType;)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->d()Landroidx/window/embedding/z3$c;

    .line 33
    move-result-object v1

    .line 34
    sget-object v2, Landroidx/window/embedding/z3$c;->d:Landroidx/window/embedding/z3$c;

    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    const/4 v3, 0x5

    .line 41
    if-eqz v2, :cond_0

    .line 43
    const/4 v1, 0x3

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object v2, Landroidx/window/embedding/z3$c;->e:Landroidx/window/embedding/z3$c;

    .line 47
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_1

    .line 53
    const/4 v1, 0x0

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object v2, Landroidx/window/embedding/z3$c;->f:Landroidx/window/embedding/z3$c;

    .line 57
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 63
    const/4 v1, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    sget-object v2, Landroidx/window/embedding/z3$c;->g:Landroidx/window/embedding/z3$c;

    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_3

    .line 73
    const/4 v1, 0x4

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    sget-object v2, Landroidx/window/embedding/z3$c;->h:Landroidx/window/embedding/z3$c;

    .line 77
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_8

    .line 83
    move v1, v3

    .line 84
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setLayoutDirection(I)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 87
    move-result-object v0

    .line 88
    const-string v1, "setLayoutDirection(...)"

    .line 90
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 96
    move-result v1

    .line 97
    if-lt v1, v3, :cond_4

    .line 99
    invoke-virtual {p0}, Landroidx/window/embedding/x;->X()Landroidx/window/extensions/embedding/WindowAttributes;

    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setWindowAttributes(Landroidx/window/extensions/embedding/WindowAttributes;)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 106
    :cond_4
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 109
    move-result v1

    .line 110
    const/4 v2, 0x7

    .line 111
    if-gt v3, v1, :cond_5

    .line 113
    if-ge v1, v2, :cond_5

    .line 115
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->b()Landroidx/window/embedding/f0;

    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v1}, Landroidx/window/embedding/f0;->a()Landroidx/window/embedding/e0;

    .line 122
    move-result-object v1

    .line 123
    invoke-direct {p0, v1}, Landroidx/window/embedding/x;->U(Landroidx/window/embedding/e0;)Landroidx/window/extensions/embedding/AnimationBackground;

    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setAnimationBackground(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 130
    :cond_5
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 133
    move-result v1

    .line 134
    const-string v3, "build(...)"

    .line 136
    if-lt v1, v2, :cond_6

    .line 138
    new-instance v1, Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 140
    invoke-direct {v1}, Landroidx/window/extensions/embedding/AnimationParams$Builder;-><init>()V

    .line 143
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->b()Landroidx/window/embedding/f0;

    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2}, Landroidx/window/embedding/f0;->a()Landroidx/window/embedding/e0;

    .line 150
    move-result-object v2

    .line 151
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->U(Landroidx/window/embedding/e0;)Landroidx/window/extensions/embedding/AnimationBackground;

    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Landroidx/window/extensions/embedding/AnimationParams$Builder;->setAnimationBackground(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->b()Landroidx/window/embedding/f0;

    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v2}, Landroidx/window/embedding/f0;->d()Landroidx/window/embedding/f0$a;

    .line 166
    move-result-object v2

    .line 167
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->V(Landroidx/window/embedding/f0$a;)I

    .line 170
    move-result v2

    .line 171
    invoke-virtual {v1, v2}, Landroidx/window/extensions/embedding/AnimationParams$Builder;->setOpenAnimationResId(I)Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->b()Landroidx/window/embedding/f0;

    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v2}, Landroidx/window/embedding/f0;->c()Landroidx/window/embedding/f0$a;

    .line 182
    move-result-object v2

    .line 183
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->V(Landroidx/window/embedding/f0$a;)I

    .line 186
    move-result v2

    .line 187
    invoke-virtual {v1, v2}, Landroidx/window/extensions/embedding/AnimationParams$Builder;->setCloseAnimationResId(I)Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->b()Landroidx/window/embedding/f0;

    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v2}, Landroidx/window/embedding/f0;->b()Landroidx/window/embedding/f0$a;

    .line 198
    move-result-object v2

    .line 199
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->V(Landroidx/window/embedding/f0$a;)I

    .line 202
    move-result v2

    .line 203
    invoke-virtual {v1, v2}, Landroidx/window/extensions/embedding/AnimationParams$Builder;->setChangeAnimationResId(I)Landroidx/window/extensions/embedding/AnimationParams$Builder;

    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, Landroidx/window/extensions/embedding/AnimationParams$Builder;->build()Landroidx/window/extensions/embedding/AnimationParams;

    .line 210
    move-result-object v1

    .line 211
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setAnimationParams(Landroidx/window/extensions/embedding/AnimationParams;)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 217
    :cond_6
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 220
    move-result v1

    .line 221
    const/4 v2, 0x6

    .line 222
    if-lt v1, v2, :cond_7

    .line 224
    invoke-virtual {p1}, Landroidx/window/embedding/z3;->c()Landroidx/window/embedding/l;

    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {p0, p1}, Landroidx/window/embedding/x;->W(Landroidx/window/embedding/l;)Landroidx/window/extensions/embedding/DividerAttributes;

    .line 231
    move-result-object p1

    .line 232
    invoke-virtual {v0, p1}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->setDividerAttributes(Landroidx/window/extensions/embedding/DividerAttributes;)Landroidx/window/extensions/embedding/SplitAttributes$Builder;

    .line 235
    :cond_7
    invoke-virtual {v0}, Landroidx/window/extensions/embedding/SplitAttributes$Builder;->build()Landroidx/window/extensions/embedding/SplitAttributes;

    .line 238
    move-result-object p1

    .line 239
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    return-object p1

    .line 243
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 245
    new-instance v1, Ljava/lang/StringBuilder;

    .line 247
    const-string v2, "Unsupported layoutDirection:"

    .line 249
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 252
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 255
    const-string p1, ".layoutDirection"

    .line 257
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    move-result-object p1

    .line 264
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 267
    throw v0

    .line 268
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 270
    const-string v0, "Failed requirement."

    .line 272
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 275
    throw p1
.end method

.method public final E(Lkotlin/jvm/functions/Function1;)Landroidx/window/reflection/JFunction2;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/embedding/b4;",
            "Landroidx/window/embedding/z3;",
            ">;)",
            "Landroidx/window/reflection/JFunction2<",
            "Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;",
            "Landroidx/window/extensions/embedding/SplitAttributes;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "calculator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/o;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/window/embedding/o;-><init>(Landroidx/window/embedding/x;Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-object v0
.end method

.method public final K(Landroid/content/Context;Landroidx/window/embedding/i4;)Landroidx/window/extensions/embedding/SplitPinRule;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/i4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "splitPinRule"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 13
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x5

    .line 18
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 21
    new-instance v0, Landroidx/window/embedding/n;

    .line 23
    invoke-direct {v0, p2, p1}, Landroidx/window/embedding/n;-><init>(Landroidx/window/embedding/i4;Landroid/content/Context;)V

    .line 26
    new-instance p1, Landroidx/window/extensions/embedding/SplitPinRule$Builder;

    .line 28
    invoke-virtual {p2}, Landroidx/window/embedding/k4;->e()Landroidx/window/embedding/z3;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p0, v1}, Landroidx/window/embedding/x;->D(Landroidx/window/embedding/z3;)Landroidx/window/extensions/embedding/SplitAttributes;

    .line 35
    move-result-object v1

    .line 36
    check-cast v0, Landroidx/window/extensions/core/util/function/Predicate;

    .line 38
    invoke-direct {p1, v1, v0}, Landroidx/window/extensions/embedding/SplitPinRule$Builder;-><init>(Landroidx/window/extensions/embedding/SplitAttributes;Landroidx/window/extensions/core/util/function/Predicate;)V

    .line 41
    invoke-virtual {p2}, Landroidx/window/embedding/i4;->k()Z

    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1, v0}, Landroidx/window/extensions/embedding/SplitPinRule$Builder;->setSticky(Z)Landroidx/window/extensions/embedding/SplitPinRule$Builder;

    .line 48
    invoke-virtual {p2}, Landroidx/window/embedding/t0;->a()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_0

    .line 54
    sget-object v0, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 56
    invoke-virtual {v0, p2}, Landroidx/window/embedding/x$a;->a(Landroidx/window/embedding/t0;)Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    :cond_0
    invoke-virtual {p1, v0}, Landroidx/window/extensions/embedding/SplitPinRule$Builder;->setTag(Ljava/lang/String;)Landroidx/window/extensions/embedding/SplitPinRule$Builder;

    .line 63
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitPinRule$Builder;->build()Landroidx/window/extensions/embedding/SplitPinRule;

    .line 66
    move-result-object p1

    .line 67
    const-string p2, "build(...)"

    .line 69
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    return-object p1
.end method

.method public final T(Landroidx/window/extensions/embedding/DividerAttributes;)Landroidx/window/embedding/l;
    .locals 5
    .param p1    # Landroidx/window/extensions/embedding/DividerAttributes;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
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
    const/4 v1, 0x6

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    if-nez p1, :cond_0

    .line 13
    sget-object p1, Landroidx/window/embedding/l;->e:Landroidx/window/embedding/l;

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getDividerType()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eq v0, v1, :cond_4

    .line 23
    const/4 v2, 0x2

    .line 24
    if-eq v0, v2, :cond_1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    new-instance v0, Landroidx/window/embedding/l$e$a;

    .line 31
    invoke-direct {v0}, Landroidx/window/embedding/l$e$a;-><init>()V

    .line 34
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getWidthDp()I

    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Landroidx/window/embedding/l$e$a;->c(I)Landroidx/window/embedding/l$e$a;

    .line 41
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getDividerColor()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v0, p1}, Landroidx/window/embedding/l$e$a;->b(I)Landroidx/window/embedding/l$e$a;

    .line 48
    invoke-virtual {v0}, Landroidx/window/embedding/l$e$a;->a()Landroidx/window/embedding/l$e;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    new-instance v0, Landroidx/window/embedding/l$d$a;

    .line 55
    invoke-direct {v0}, Landroidx/window/embedding/l$d$a;-><init>()V

    .line 58
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getWidthDp()I

    .line 61
    move-result v2

    .line 62
    invoke-virtual {v0, v2}, Landroidx/window/embedding/l$d$a;->e(I)Landroidx/window/embedding/l$d$a;

    .line 65
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getDividerColor()I

    .line 68
    move-result v2

    .line 69
    invoke-virtual {v0, v2}, Landroidx/window/embedding/l$d$a;->b(I)Landroidx/window/embedding/l$d$a;

    .line 72
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getPrimaryMinRatio()F

    .line 75
    move-result v2

    .line 76
    const/high16 v3, -0x40800000    # -1.0f

    .line 78
    cmpg-float v2, v2, v3

    .line 80
    if-nez v2, :cond_2

    .line 82
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getPrimaryMaxRatio()F

    .line 85
    move-result v2

    .line 86
    cmpg-float v2, v2, v3

    .line 88
    if-nez v2, :cond_2

    .line 90
    sget-object v2, Landroidx/window/embedding/l$c;->b:Landroidx/window/embedding/l$c;

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance v2, Landroidx/window/embedding/l$c$c;

    .line 95
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getPrimaryMinRatio()F

    .line 98
    move-result v3

    .line 99
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getPrimaryMaxRatio()F

    .line 102
    move-result v4

    .line 103
    invoke-direct {v2, v3, v4}, Landroidx/window/embedding/l$c$c;-><init>(FF)V

    .line 106
    :goto_0
    invoke-virtual {v0, v2}, Landroidx/window/embedding/l$d$a;->c(Landroidx/window/embedding/l$c;)Landroidx/window/embedding/l$d$a;

    .line 109
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 112
    move-result v2

    .line 113
    const/4 v3, 0x7

    .line 114
    if-lt v2, v3, :cond_3

    .line 116
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->isDraggingToFullscreenAllowed()Z

    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_3

    .line 122
    goto :goto_1

    .line 123
    :cond_3
    const/4 v1, 0x0

    .line 124
    :goto_1
    invoke-virtual {v0, v1}, Landroidx/window/embedding/l$d$a;->d(Z)Landroidx/window/embedding/l$d$a;

    .line 127
    invoke-virtual {v0}, Landroidx/window/embedding/l$d$a;->a()Landroidx/window/embedding/l$d;

    .line 130
    move-result-object p1

    .line 131
    return-object p1

    .line 132
    :cond_4
    new-instance v0, Landroidx/window/embedding/l$e$a;

    .line 134
    invoke-direct {v0}, Landroidx/window/embedding/l$e$a;-><init>()V

    .line 137
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getWidthDp()I

    .line 140
    move-result v1

    .line 141
    invoke-virtual {v0, v1}, Landroidx/window/embedding/l$e$a;->c(I)Landroidx/window/embedding/l$e$a;

    .line 144
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/DividerAttributes;->getDividerColor()I

    .line 147
    move-result p1

    .line 148
    invoke-virtual {v0, p1}, Landroidx/window/embedding/l$e$a;->b(I)Landroidx/window/embedding/l$e$a;

    .line 151
    invoke-virtual {v0}, Landroidx/window/embedding/l$e$a;->a()Landroidx/window/embedding/l$e;

    .line 154
    move-result-object p1

    .line 155
    return-object p1
.end method

.method public final W(Landroidx/window/embedding/l;)Landroidx/window/extensions/embedding/DividerAttributes;
    .locals 6
    .param p1    # Landroidx/window/embedding/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "dividerAttributes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x6

    .line 13
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 16
    sget-object v0, Landroidx/window/embedding/l;->e:Landroidx/window/embedding/l;

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance v0, Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 24
    instance-of v1, p1, Landroidx/window/embedding/l$e;

    .line 26
    const/4 v2, 0x1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    move v1, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v1, p1, Landroidx/window/embedding/l$d;

    .line 33
    if-eqz v1, :cond_5

    .line 35
    const/4 v1, 0x2

    .line 36
    :goto_0
    invoke-direct {v0, v1}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;-><init>(I)V

    .line 39
    invoke-virtual {p1}, Landroidx/window/embedding/l;->a()I

    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setDividerColor(I)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1}, Landroidx/window/embedding/l;->b()I

    .line 50
    move-result v1

    .line 51
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setWidthDp(I)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 54
    move-result-object v0

    .line 55
    const-string v1, "setWidthDp(...)"

    .line 57
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    instance-of v1, p1, Landroidx/window/embedding/l$d;

    .line 62
    const/4 v3, 0x7

    .line 63
    if-eqz v1, :cond_3

    .line 65
    move-object v1, p1

    .line 66
    check-cast v1, Landroidx/window/embedding/l$d;

    .line 68
    invoke-virtual {v1}, Landroidx/window/embedding/l$d;->c()Landroidx/window/embedding/l$c;

    .line 71
    move-result-object v4

    .line 72
    instance-of v4, v4, Landroidx/window/embedding/l$c$c;

    .line 74
    if-eqz v4, :cond_2

    .line 76
    invoke-virtual {v1}, Landroidx/window/embedding/l$d;->c()Landroidx/window/embedding/l$c;

    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Landroidx/window/embedding/l$c$c;

    .line 82
    invoke-virtual {v4}, Landroidx/window/embedding/l$c$c;->b()F

    .line 85
    move-result v4

    .line 86
    invoke-virtual {v0, v4}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setPrimaryMinRatio(F)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v1}, Landroidx/window/embedding/l$d;->c()Landroidx/window/embedding/l$c;

    .line 93
    move-result-object v5

    .line 94
    check-cast v5, Landroidx/window/embedding/l$c$c;

    .line 96
    invoke-virtual {v5}, Landroidx/window/embedding/l$c$c;->a()F

    .line 99
    move-result v5

    .line 100
    invoke-virtual {v4, v5}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setPrimaryMaxRatio(F)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 103
    :cond_2
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 106
    move-result v4

    .line 107
    if-lt v4, v3, :cond_3

    .line 109
    invoke-virtual {v1}, Landroidx/window/embedding/l$d;->d()Z

    .line 112
    move-result v1

    .line 113
    invoke-virtual {v0, v1}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setDraggingToFullscreenAllowed(Z)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 116
    :cond_3
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 119
    move-result v1

    .line 120
    if-ne v1, v3, :cond_4

    .line 122
    invoke-virtual {p1}, Landroidx/window/embedding/l;->b()I

    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_4

    .line 128
    invoke-virtual {v0, v2}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->setWidthDp(I)Landroidx/window/extensions/embedding/DividerAttributes$Builder;

    .line 131
    :cond_4
    invoke-virtual {v0}, Landroidx/window/extensions/embedding/DividerAttributes$Builder;->build()Landroidx/window/extensions/embedding/DividerAttributes;

    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 138
    new-instance v1, Ljava/lang/StringBuilder;

    .line 140
    const-string v2, "Unknown divider attributes "

    .line 142
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    move-result-object p1

    .line 152
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    throw v0
.end method

.method public final X()Landroidx/window/extensions/embedding/WindowAttributes;
    .locals 3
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
    const/4 v1, 0x5

    .line 8
    invoke-virtual {v0, v1}, Landroidx/window/h;->e(I)V

    .line 11
    new-instance v0, Landroidx/window/extensions/embedding/WindowAttributes;

    .line 13
    iget-object v1, p0, Landroidx/window/embedding/x;->e:Landroidx/window/embedding/r0;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-virtual {v1}, Landroidx/window/embedding/r0;->a()Landroidx/window/embedding/r0$b;

    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    sget-object v2, Landroidx/window/embedding/r0$b;->d:Landroidx/window/embedding/r0$b;

    .line 25
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    const/4 v1, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    :goto_1
    invoke-direct {v0, v1}, Landroidx/window/extensions/embedding/WindowAttributes;-><init>(I)V

    .line 37
    return-object v0
.end method

.method public final n()Landroidx/window/embedding/r0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/x;->e:Landroidx/window/embedding/r0;

    .line 3
    return-object v0
.end method

.method public final q(Landroidx/window/embedding/r0;)V
    .locals 0
    .param p1    # Landroidx/window/embedding/r0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/embedding/x;->e:Landroidx/window/embedding/r0;

    .line 3
    return-void
.end method

.method public final r(Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;)Landroidx/window/embedding/b4;
    .locals 9
    .param p1    # Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "params"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getParentWindowMetrics()Landroid/view/WindowMetrics;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getParentWindowMetrics(...)"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getParentConfiguration()Landroid/content/res/Configuration;

    .line 18
    move-result-object v4

    .line 19
    const-string v1, "getParentConfiguration(...)"

    .line 21
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getParentWindowLayoutInfo()Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 27
    move-result-object v1

    .line 28
    const-string v2, "getParentWindowLayoutInfo(...)"

    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getDefaultSplitAttributes()Landroidx/window/extensions/embedding/SplitAttributes;

    .line 36
    move-result-object v2

    .line 37
    const-string v3, "getDefaultSplitAttributes(...)"

    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->areDefaultConstraintsSatisfied()Z

    .line 45
    move-result v7

    .line 46
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getSplitRuleTag()Ljava/lang/String;

    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_1

    .line 52
    sget-object v3, Landroidx/window/embedding/x;->f:Landroidx/window/embedding/x$a;

    .line 54
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getSplitRuleTag()Ljava/lang/String;

    .line 57
    move-result-object v5

    .line 58
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v3, v5}, Landroidx/window/embedding/x$a;->d(Ljava/lang/String;)Z

    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributesCalculatorParams;->getSplitRuleTag()Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    :goto_0
    move-object v8, p1

    .line 73
    goto :goto_2

    .line 74
    :cond_1
    :goto_1
    const/4 p1, 0x0

    .line 75
    goto :goto_0

    .line 76
    :goto_2
    sget-object p1, Landroidx/window/layout/util/l;->a:Landroidx/window/layout/util/l$a;

    .line 78
    invoke-virtual {p1}, Landroidx/window/layout/util/l$a;->a()Landroidx/window/layout/util/l;

    .line 81
    move-result-object p1

    .line 82
    invoke-interface {p1, v4, v0}, Landroidx/window/layout/util/l;->b(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F

    .line 85
    move-result p1

    .line 86
    sget-object v3, Landroidx/window/layout/z;->a:Landroidx/window/layout/z$a;

    .line 88
    invoke-virtual {v3, v0, p1}, Landroidx/window/layout/z$a;->i(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;

    .line 91
    move-result-object v3

    .line 92
    move-object p1, v2

    .line 93
    new-instance v2, Landroidx/window/embedding/b4;

    .line 95
    sget-object v0, Landroidx/window/layout/adapter/extensions/h;->a:Landroidx/window/layout/adapter/extensions/h;

    .line 97
    invoke-virtual {v0, v3, v1}, Landroidx/window/layout/adapter/extensions/h;->c(Landroidx/window/layout/w;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;

    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {p0, p1}, Landroidx/window/embedding/x;->x(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;

    .line 104
    move-result-object v6

    .line 105
    invoke-direct/range {v2 .. v8}, Landroidx/window/embedding/b4;-><init>(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Landroidx/window/embedding/z3;ZLjava/lang/String;)V

    .line 108
    return-object v2
.end method

.method public final t(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/window/extensions/embedding/SplitInfo;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitInfoList"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    const/16 v1, 0xa

    .line 12
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroidx/window/extensions/embedding/SplitInfo;

    .line 35
    invoke-direct {p0, v1}, Landroidx/window/embedding/x;->s(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/f4;

    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v0
.end method

.method public final u(Landroid/content/Context;Ljava/util/Set;)Ljava/util/Set;
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Set<",
            "+",
            "Landroidx/window/embedding/t0;",
            ">;)",
            "Ljava/util/Set<",
            "Landroidx/window/extensions/embedding/EmbeddingRule;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "rules"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/window/embedding/x;->a:Landroidx/window/core/k;

    .line 13
    invoke-virtual {v0}, Landroidx/window/core/k;->c()Ljava/lang/Class;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    sget-object p1, Lkotlin/collections/EmptySet;->a:Lkotlin/collections/EmptySet;

    .line 21
    return-object p1

    .line 22
    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    .line 24
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    const/16 v2, 0xa

    .line 28
    invoke-static {p2, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 31
    move-result v2

    .line 32
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    move-result-object p2

    .line 39
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_4

    .line 45
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Landroidx/window/embedding/t0;

    .line 51
    instance-of v3, v2, Landroidx/window/embedding/h4;

    .line 53
    if-eqz v3, :cond_1

    .line 55
    check-cast v2, Landroidx/window/embedding/h4;

    .line 57
    invoke-direct {p0, p1, v2, v0}, Landroidx/window/embedding/x;->G(Landroid/content/Context;Landroidx/window/embedding/h4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPairRule;

    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Landroidx/window/extensions/embedding/EmbeddingRule;

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    instance-of v3, v2, Landroidx/window/embedding/j4;

    .line 66
    if-eqz v3, :cond_2

    .line 68
    check-cast v2, Landroidx/window/embedding/j4;

    .line 70
    invoke-direct {p0, p1, v2, v0}, Landroidx/window/embedding/x;->M(Landroid/content/Context;Landroidx/window/embedding/j4;Ljava/lang/Class;)Landroidx/window/extensions/embedding/SplitPlaceholderRule;

    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Landroidx/window/extensions/embedding/EmbeddingRule;

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    instance-of v3, v2, Landroidx/window/embedding/g;

    .line 79
    if-eqz v3, :cond_3

    .line 81
    check-cast v2, Landroidx/window/embedding/g;

    .line 83
    invoke-direct {p0, v2, v0}, Landroidx/window/embedding/x;->z(Landroidx/window/embedding/g;Ljava/lang/Class;)Landroidx/window/extensions/embedding/ActivityRule;

    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Landroidx/window/extensions/embedding/EmbeddingRule;

    .line 89
    :goto_1
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 95
    const-string p2, "Unsupported rule type"

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1

    .line 101
    :cond_4
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->f6(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method public final v(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;
    .locals 3
    .param p1    # Landroidx/window/extensions/embedding/ActivityStack;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activityStack"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-gt v1, v0, :cond_0

    .line 13
    const/4 v1, 0x5

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/window/embedding/x;->b:Landroidx/window/embedding/x$b;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/window/embedding/x$b;->r(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance v0, Landroidx/window/embedding/h;

    .line 25
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStack;->getActivities()Ljava/util/List;

    .line 28
    move-result-object v1

    .line 29
    const-string v2, "getActivities(...)"

    .line 31
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStack;->isEmpty()Z

    .line 37
    move-result v2

    .line 38
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ActivityStack;->getActivityStackToken()Landroidx/window/extensions/embedding/ActivityStack$Token;

    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v0, v1, v2, p1}, Landroidx/window/embedding/h;-><init>(Ljava/util/List;ZLandroidx/window/extensions/embedding/ActivityStack$Token;)V

    .line 45
    return-object v0
.end method

.method public final w(Landroidx/window/extensions/embedding/ParentContainerInfo;)Landroidx/window/embedding/k1;
    .locals 7
    .param p1    # Landroidx/window/extensions/embedding/ParentContainerInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "parentContainerInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getConfiguration()Landroid/content/res/Configuration;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getConfiguration(...)"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    sget-object v2, Landroidx/window/layout/util/l;->a:Landroidx/window/layout/util/l$a;

    .line 17
    invoke-virtual {v2}, Landroidx/window/layout/util/l$a;->a()Landroidx/window/layout/util/l;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getConfiguration()Landroid/content/res/Configuration;

    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowMetrics()Landroid/view/WindowMetrics;

    .line 31
    move-result-object v1

    .line 32
    const-string v4, "getWindowMetrics(...)"

    .line 34
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-interface {v2, v3, v1}, Landroidx/window/layout/util/l;->b(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F

    .line 40
    move-result v1

    .line 41
    sget-object v2, Landroidx/window/layout/z;->a:Landroidx/window/layout/z$a;

    .line 43
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowMetrics()Landroid/view/WindowMetrics;

    .line 46
    move-result-object v3

    .line 47
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    invoke-virtual {v2, v3, v1}, Landroidx/window/layout/z$a;->i(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;

    .line 53
    move-result-object v2

    .line 54
    new-instance v3, Landroidx/window/embedding/k1;

    .line 56
    new-instance v4, Landroidx/window/core/c;

    .line 58
    invoke-virtual {v2}, Landroidx/window/layout/w;->a()Landroid/graphics/Rect;

    .line 61
    move-result-object v5

    .line 62
    invoke-direct {v4, v5}, Landroidx/window/core/c;-><init>(Landroid/graphics/Rect;)V

    .line 65
    sget-object v5, Landroidx/window/layout/adapter/extensions/h;->a:Landroidx/window/layout/adapter/extensions/h;

    .line 67
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/ParentContainerInfo;->getWindowLayoutInfo()Landroidx/window/extensions/layout/WindowLayoutInfo;

    .line 70
    move-result-object p1

    .line 71
    const-string v6, "getWindowLayoutInfo(...)"

    .line 73
    invoke-static {p1, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    invoke-virtual {v5, v2, p1}, Landroidx/window/layout/adapter/extensions/h;->c(Landroidx/window/layout/w;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;

    .line 79
    move-result-object p1

    .line 80
    invoke-direct {v3, v4, p1, v0, v1}, Landroidx/window/embedding/k1;-><init>(Landroidx/window/core/c;Landroidx/window/layout/v;Landroid/content/res/Configuration;F)V

    .line 83
    return-object v3
.end method

.method public final x(Landroidx/window/extensions/embedding/SplitAttributes;)Landroidx/window/embedding/z3;
    .locals 5
    .param p1    # Landroidx/window/extensions/embedding/SplitAttributes;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "splitAttributes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/embedding/z3$a;

    .line 8
    invoke-direct {v0}, Landroidx/window/embedding/z3$a;-><init>()V

    .line 11
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getSplitType()Landroidx/window/extensions/embedding/SplitAttributes$SplitType;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "getSplitType(...)"

    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    instance-of v2, v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$HingeSplitType;

    .line 22
    if-eqz v2, :cond_0

    .line 24
    sget-object v1, Landroidx/window/embedding/z3$d;->f:Landroidx/window/embedding/z3$d;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    instance-of v2, v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$ExpandContainersSplitType;

    .line 29
    if-eqz v2, :cond_1

    .line 31
    sget-object v1, Landroidx/window/embedding/z3$d;->d:Landroidx/window/embedding/z3$d;

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    instance-of v2, v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 36
    if-eqz v2, :cond_a

    .line 38
    sget-object v2, Landroidx/window/embedding/z3$d;->c:Landroidx/window/embedding/z3$d$a;

    .line 40
    check-cast v1, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;

    .line 42
    invoke-virtual {v1}, Landroidx/window/extensions/embedding/SplitAttributes$SplitType$RatioSplitType;->getRatio()F

    .line 45
    move-result v1

    .line 46
    invoke-virtual {v2, v1}, Landroidx/window/embedding/z3$d$a;->c(F)Landroidx/window/embedding/z3$d;

    .line 49
    move-result-object v1

    .line 50
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/window/embedding/z3$a;->e(Landroidx/window/embedding/z3$d;)Landroidx/window/embedding/z3$a;

    .line 53
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getLayoutDirection()I

    .line 56
    move-result v1

    .line 57
    const/4 v2, 0x5

    .line 58
    if-eqz v1, :cond_6

    .line 60
    const/4 v3, 0x1

    .line 61
    if-eq v1, v3, :cond_5

    .line 63
    const/4 v3, 0x3

    .line 64
    if-eq v1, v3, :cond_4

    .line 66
    const/4 v3, 0x4

    .line 67
    if-eq v1, v3, :cond_3

    .line 69
    if-ne v1, v2, :cond_2

    .line 71
    sget-object v1, Landroidx/window/embedding/z3$c;->h:Landroidx/window/embedding/z3$c;

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 76
    const-string v0, "Unknown layout direction: "

    .line 78
    invoke-static {v0, v1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    throw p1

    .line 86
    :cond_3
    sget-object v1, Landroidx/window/embedding/z3$c;->g:Landroidx/window/embedding/z3$c;

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    sget-object v1, Landroidx/window/embedding/z3$c;->d:Landroidx/window/embedding/z3$c;

    .line 91
    goto :goto_1

    .line 92
    :cond_5
    sget-object v1, Landroidx/window/embedding/z3$c;->f:Landroidx/window/embedding/z3$c;

    .line 94
    goto :goto_1

    .line 95
    :cond_6
    sget-object v1, Landroidx/window/embedding/z3$c;->e:Landroidx/window/embedding/z3$c;

    .line 97
    :goto_1
    invoke-virtual {v0, v1}, Landroidx/window/embedding/z3$a;->d(Landroidx/window/embedding/z3$c;)Landroidx/window/embedding/z3$a;

    .line 100
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 103
    move-result v1

    .line 104
    const-string v3, "getAnimationBackground(...)"

    .line 106
    const/4 v4, 0x7

    .line 107
    if-gt v2, v1, :cond_7

    .line 109
    if-ge v1, v4, :cond_7

    .line 111
    new-instance v1, Landroidx/window/embedding/f0$b;

    .line 113
    invoke-direct {v1}, Landroidx/window/embedding/f0$b;-><init>()V

    .line 116
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getAnimationBackground()Landroidx/window/extensions/embedding/AnimationBackground;

    .line 119
    move-result-object v2

    .line 120
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->R(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/embedding/e0;

    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1, v2}, Landroidx/window/embedding/f0$b;->b(Landroidx/window/embedding/e0;)Landroidx/window/embedding/f0$b;

    .line 130
    invoke-virtual {v1}, Landroidx/window/embedding/f0$b;->a()Landroidx/window/embedding/f0;

    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0, v1}, Landroidx/window/embedding/z3$a;->b(Landroidx/window/embedding/f0;)Landroidx/window/embedding/z3$a;

    .line 137
    :cond_7
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 140
    move-result v1

    .line 141
    if-lt v1, v4, :cond_8

    .line 143
    new-instance v1, Landroidx/window/embedding/f0$b;

    .line 145
    invoke-direct {v1}, Landroidx/window/embedding/f0$b;-><init>()V

    .line 148
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getAnimationParams()Landroidx/window/extensions/embedding/AnimationParams;

    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/AnimationParams;->getAnimationBackground()Landroidx/window/extensions/embedding/AnimationBackground;

    .line 155
    move-result-object v2

    .line 156
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->R(Landroidx/window/extensions/embedding/AnimationBackground;)Landroidx/window/embedding/e0;

    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v1, v2}, Landroidx/window/embedding/f0$b;->b(Landroidx/window/embedding/e0;)Landroidx/window/embedding/f0$b;

    .line 166
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getAnimationParams()Landroidx/window/extensions/embedding/AnimationParams;

    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/AnimationParams;->getOpenAnimationResId()I

    .line 173
    move-result v2

    .line 174
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->S(I)Landroidx/window/embedding/f0$a;

    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v1, v2}, Landroidx/window/embedding/f0$b;->e(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;

    .line 181
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getAnimationParams()Landroidx/window/extensions/embedding/AnimationParams;

    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/AnimationParams;->getCloseAnimationResId()I

    .line 188
    move-result v2

    .line 189
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->S(I)Landroidx/window/embedding/f0$a;

    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {v1, v2}, Landroidx/window/embedding/f0$b;->d(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;

    .line 196
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getAnimationParams()Landroidx/window/extensions/embedding/AnimationParams;

    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Landroidx/window/extensions/embedding/AnimationParams;->getChangeAnimationResId()I

    .line 203
    move-result v2

    .line 204
    invoke-direct {p0, v2}, Landroidx/window/embedding/x;->S(I)Landroidx/window/embedding/f0$a;

    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v1, v2}, Landroidx/window/embedding/f0$b;->c(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;

    .line 211
    invoke-virtual {v1}, Landroidx/window/embedding/f0$b;->a()Landroidx/window/embedding/f0;

    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v0, v1}, Landroidx/window/embedding/z3$a;->b(Landroidx/window/embedding/f0;)Landroidx/window/embedding/z3$a;

    .line 218
    :cond_8
    invoke-direct {p0}, Landroidx/window/embedding/x;->p()I

    .line 221
    move-result v1

    .line 222
    const/4 v2, 0x6

    .line 223
    if-lt v1, v2, :cond_9

    .line 225
    invoke-virtual {p1}, Landroidx/window/extensions/embedding/SplitAttributes;->getDividerAttributes()Landroidx/window/extensions/embedding/DividerAttributes;

    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p0, p1}, Landroidx/window/embedding/x;->T(Landroidx/window/extensions/embedding/DividerAttributes;)Landroidx/window/embedding/l;

    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {v0, p1}, Landroidx/window/embedding/z3$a;->c(Landroidx/window/embedding/l;)Landroidx/window/embedding/z3$a;

    .line 236
    :cond_9
    invoke-virtual {v0}, Landroidx/window/embedding/z3$a;->a()Landroidx/window/embedding/z3;

    .line 239
    move-result-object p1

    .line 240
    return-object p1

    .line 241
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 243
    new-instance v0, Ljava/lang/StringBuilder;

    .line 245
    const-string v2, "Unknown split type: "

    .line 247
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 250
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 253
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    move-result-object v0

    .line 257
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 260
    throw p1
.end method

.method public final y(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/window/extensions/embedding/ActivityStack;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/window/embedding/h;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activityStacks"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    const/16 v1, 0xa

    .line 12
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroidx/window/extensions/embedding/ActivityStack;

    .line 35
    invoke-virtual {p0, v1}, Landroidx/window/embedding/x;->v(Landroidx/window/extensions/embedding/ActivityStack;)Landroidx/window/embedding/h;

    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v0
.end method

.class final Landroidx/compose/foundation/q2;
.super Ljava/lang/Object;
.source "AndroidOverscroll.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1078:1\n1#2:1079\n54#3:1080\n59#3:1082\n59#3:1084\n54#3:1086\n54#3:1088\n59#3:1090\n54#3:1092\n59#3:1094\n59#3:1096\n54#3:1098\n59#3:1100\n54#3:1102\n54#3:1104\n59#3:1106\n54#3:1108\n59#3:1110\n59#3:1112\n54#3:1114\n59#3:1116\n54#3:1118\n85#4:1081\n90#4:1083\n90#4:1085\n85#4:1087\n85#4:1089\n90#4:1091\n85#4:1093\n90#4:1095\n90#4:1097\n85#4:1099\n90#4:1101\n85#4:1103\n85#4:1105\n90#4:1107\n85#4:1109\n90#4:1111\n90#4:1113\n85#4:1115\n90#4:1117\n85#4:1119\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n*L\n1039#1:1080\n1039#1:1082\n1041#1:1084\n1041#1:1086\n1048#1:1088\n1048#1:1090\n1049#1:1092\n1049#1:1094\n1050#1:1096\n1050#1:1098\n1051#1:1100\n1051#1:1102\n1053#1:1104\n1053#1:1106\n1054#1:1108\n1054#1:1110\n1055#1:1112\n1055#1:1114\n1056#1:1116\n1056#1:1118\n1039#1:1081\n1039#1:1083\n1041#1:1085\n1041#1:1087\n1048#1:1089\n1048#1:1091\n1049#1:1093\n1049#1:1095\n1050#1:1097\n1050#1:1099\n1051#1:1101\n1051#1:1103\n1053#1:1105\n1053#1:1107\n1054#1:1109\n1054#1:1111\n1055#1:1113\n1055#1:1115\n1056#1:1117\n1056#1:1119\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0019\u0008\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ$\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0086\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u0016J\r\u0010\u001d\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u0016J\r\u0010\u001f\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001f\u0010\u0016J\r\u0010 \u001a\u00020\u0014\u00a2\u0006\u0004\u0008 \u0010\u0016J\r\u0010!\u001a\u00020\u0014\u00a2\u0006\u0004\u0008!\u0010\u0016J\r\u0010\"\u001a\u00020\n\u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\n\u00a2\u0006\u0004\u0008$\u0010#J\r\u0010%\u001a\u00020\n\u00a2\u0006\u0004\u0008%\u0010#J\r\u0010&\u001a\u00020\n\u00a2\u0006\u0004\u0008&\u0010#J\r\u0010\'\u001a\u00020\n\u00a2\u0006\u0004\u0008\'\u0010#J\r\u0010(\u001a\u00020\n\u00a2\u0006\u0004\u0008(\u0010#J\r\u0010)\u001a\u00020\n\u00a2\u0006\u0004\u0008)\u0010#J\r\u0010*\u001a\u00020\n\u00a2\u0006\u0004\u0008*\u0010#J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\u0008-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u00106R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u00106R\u001a\u0010A\u001a\u00020\u0014*\u0004\u0018\u00010\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010@R\u001a\u0010C\u001a\u00020\u0014*\u0004\u0018\u00010\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010@\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/foundation/q2;",
        "",
        "Landroid/content/Context;",
        "context",
        "",
        "glowColor",
        "<init>",
        "(Landroid/content/Context;I)V",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroid/widget/EdgeEffect;",
        "e",
        "(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;",
        "Lkotlin/Function1;",
        "",
        "action",
        "g",
        "(Lkotlin/jvm/functions/Function1;)V",
        "f",
        "()V",
        "",
        "C",
        "()Z",
        "s",
        "v",
        "y",
        "B",
        "r",
        "u",
        "x",
        "A",
        "q",
        "t",
        "w",
        "n",
        "()Landroid/widget/EdgeEffect;",
        "h",
        "j",
        "l",
        "o",
        "i",
        "k",
        "m",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "D",
        "(J)V",
        "a",
        "Landroid/content/Context;",
        "b",
        "I",
        "c",
        "J",
        "d",
        "Landroid/widget/EdgeEffect;",
        "topEffect",
        "bottomEffect",
        "leftEffect",
        "rightEffect",
        "topEffectNegation",
        "bottomEffectNegation",
        "leftEffectNegation",
        "rightEffectNegation",
        "z",
        "(Landroid/widget/EdgeEffect;)Z",
        "isStretched",
        "p",
        "isAnimating",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1078:1\n1#2:1079\n54#3:1080\n59#3:1082\n59#3:1084\n54#3:1086\n54#3:1088\n59#3:1090\n54#3:1092\n59#3:1094\n59#3:1096\n54#3:1098\n59#3:1100\n54#3:1102\n54#3:1104\n59#3:1106\n54#3:1108\n59#3:1110\n59#3:1112\n54#3:1114\n59#3:1116\n54#3:1118\n85#4:1081\n90#4:1083\n90#4:1085\n85#4:1087\n85#4:1089\n90#4:1091\n85#4:1093\n90#4:1095\n90#4:1097\n85#4:1099\n90#4:1101\n85#4:1103\n85#4:1105\n90#4:1107\n85#4:1109\n90#4:1111\n90#4:1113\n85#4:1115\n90#4:1117\n85#4:1119\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n*L\n1039#1:1080\n1039#1:1082\n1041#1:1084\n1041#1:1086\n1048#1:1088\n1048#1:1090\n1049#1:1092\n1049#1:1094\n1050#1:1096\n1050#1:1098\n1051#1:1100\n1051#1:1102\n1053#1:1104\n1053#1:1106\n1054#1:1108\n1054#1:1110\n1055#1:1112\n1055#1:1114\n1056#1:1116\n1056#1:1118\n1039#1:1081\n1039#1:1083\n1041#1:1085\n1041#1:1087\n1048#1:1089\n1048#1:1091\n1049#1:1093\n1049#1:1095\n1050#1:1097\n1050#1:1099\n1051#1:1101\n1051#1:1103\n1053#1:1105\n1053#1:1107\n1054#1:1109\n1054#1:1111\n1055#1:1113\n1055#1:1115\n1056#1:1117\n1056#1:1119\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private c:J

.field private d:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroid/widget/EdgeEffect;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/q2;->a:Landroid/content/Context;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/q2;->b:I

    .line 8
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 16
    move-result-wide p1

    .line 17
    iput-wide p1, p0, Landroidx/compose/foundation/q2;->c:J

    .line 19
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/foundation/q2;)Landroid/widget/EdgeEffect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/foundation/q2;)Landroid/widget/EdgeEffect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/q2;)Landroid/widget/EdgeEffect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/q2;)Landroid/widget/EdgeEffect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    return-object p0
.end method

.method private final e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/q2;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/o2;->b(Landroid/content/Context;)Landroid/widget/EdgeEffect;

    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Landroidx/compose/foundation/q2;->b:I

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/EdgeEffect;->setColor(I)V

    .line 14
    iget-wide v1, p0, Landroidx/compose/foundation/q2;->c:J

    .line 16
    sget-object v3, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 18
    invoke-static {v3, v1, v2}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 24
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 26
    const-wide v2, 0xffffffffL

    .line 31
    const/16 v4, 0x20

    .line 33
    if-ne p1, v1, :cond_0

    .line 35
    iget-wide v5, p0, Landroidx/compose/foundation/q2;->c:J

    .line 37
    shr-long v7, v5, v4

    .line 39
    long-to-int p1, v7

    .line 40
    and-long v1, v5, v2

    .line 42
    long-to-int v1, v1

    .line 43
    invoke-virtual {v0, p1, v1}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 46
    return-object v0

    .line 47
    :cond_0
    iget-wide v5, p0, Landroidx/compose/foundation/q2;->c:J

    .line 49
    and-long v1, v5, v2

    .line 51
    long-to-int p1, v1

    .line 52
    shr-long v1, v5, v4

    .line 54
    long-to-int v1, v1

    .line 55
    invoke-virtual {v0, p1, v1}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 58
    :cond_1
    return-object v0
.end method

.method private final p(Landroid/widget/EdgeEffect;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 8
    move-result p1

    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 11
    return p1
.end method

.method private final z(Landroid/widget/EdgeEffect;)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Landroidx/compose/foundation/o2;->a:Landroidx/compose/foundation/o2;

    .line 7
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/o2;->c(Landroid/widget/EdgeEffect;)F

    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpg-float p1, p1, v1

    .line 14
    const/4 v1, 0x1

    .line 15
    if-nez p1, :cond_1

    .line 17
    move v0, v1

    .line 18
    :cond_1
    xor-int/lit8 p1, v0, 0x1

    .line 20
    return p1
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->p(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->h:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final C()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final D(J)V
    .locals 7

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/q2;->c:J

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 5
    const-wide v1, 0xffffffffL

    .line 10
    const/16 v3, 0x20

    .line 12
    if-eqz v0, :cond_0

    .line 14
    shr-long v4, p1, v3

    .line 16
    long-to-int v4, v4

    .line 17
    and-long v5, p1, v1

    .line 19
    long-to-int v5, v5

    .line 20
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 25
    if-eqz v0, :cond_1

    .line 27
    shr-long v4, p1, v3

    .line 29
    long-to-int v4, v4

    .line 30
    and-long v5, p1, v1

    .line 32
    long-to-int v5, v5

    .line 33
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 36
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 38
    if-eqz v0, :cond_2

    .line 40
    and-long v4, p1, v1

    .line 42
    long-to-int v4, v4

    .line 43
    shr-long v5, p1, v3

    .line 45
    long-to-int v5, v5

    .line 46
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 49
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 51
    if-eqz v0, :cond_3

    .line 53
    and-long v4, p1, v1

    .line 55
    long-to-int v4, v4

    .line 56
    shr-long v5, p1, v3

    .line 58
    long-to-int v5, v5

    .line 59
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 62
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/q2;->h:Landroid/widget/EdgeEffect;

    .line 64
    if-eqz v0, :cond_4

    .line 66
    shr-long v4, p1, v3

    .line 68
    long-to-int v4, v4

    .line 69
    and-long v5, p1, v1

    .line 71
    long-to-int v5, v5

    .line 72
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 75
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/q2;->i:Landroid/widget/EdgeEffect;

    .line 77
    if-eqz v0, :cond_5

    .line 79
    shr-long v4, p1, v3

    .line 81
    long-to-int v4, v4

    .line 82
    and-long v5, p1, v1

    .line 84
    long-to-int v5, v5

    .line 85
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 88
    :cond_5
    iget-object v0, p0, Landroidx/compose/foundation/q2;->j:Landroid/widget/EdgeEffect;

    .line 90
    if-eqz v0, :cond_6

    .line 92
    and-long v4, p1, v1

    .line 94
    long-to-int v4, v4

    .line 95
    shr-long v5, p1, v3

    .line 97
    long-to-int v5, v5

    .line 98
    invoke-virtual {v0, v4, v5}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 101
    :cond_6
    iget-object v0, p0, Landroidx/compose/foundation/q2;->k:Landroid/widget/EdgeEffect;

    .line 103
    if-eqz v0, :cond_7

    .line 105
    and-long/2addr v1, p1

    .line 106
    long-to-int v1, v1

    .line 107
    shr-long/2addr p1, v3

    .line 108
    long-to-int p1, p1

    .line 109
    invoke-virtual {v0, v1, p1}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 112
    :cond_7
    return-void
.end method

.method public final f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 17
    if-eqz v0, :cond_2

    .line 19
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 22
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 24
    if-eqz v0, :cond_3

    .line 26
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 29
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/q2;->h:Landroid/widget/EdgeEffect;

    .line 31
    if-eqz v0, :cond_4

    .line 33
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 36
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/q2;->i:Landroid/widget/EdgeEffect;

    .line 38
    if-eqz v0, :cond_5

    .line 40
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 43
    :cond_5
    iget-object v0, p0, Landroidx/compose/foundation/q2;->j:Landroid/widget/EdgeEffect;

    .line 45
    if-eqz v0, :cond_6

    .line 47
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 50
    :cond_6
    iget-object v0, p0, Landroidx/compose/foundation/q2;->k:Landroid/widget/EdgeEffect;

    .line 52
    if-eqz v0, :cond_7

    .line 54
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    .line 57
    :cond_7
    return-void
.end method

.method public final g(Lkotlin/jvm/functions/Function1;)V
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
            "Landroid/widget/EdgeEffect;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 17
    if-eqz v0, :cond_2

    .line 19
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 24
    if-eqz v0, :cond_3

    .line 26
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    :cond_3
    return-void
.end method

.method public final h()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final i()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->i:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->i:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final j()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final k()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->j:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->j:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final l()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final m()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->k:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->k:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final n()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->d:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final o()Landroid/widget/EdgeEffect;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->h:Landroid/widget/EdgeEffect;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->e(Landroidx/compose/foundation/gestures/u3;)Landroid/widget/EdgeEffect;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/q2;->h:Landroid/widget/EdgeEffect;

    .line 13
    :cond_0
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->p(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->i:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->e:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->p(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->j:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->f:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->p(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->k:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/q2;->g:Landroid/widget/EdgeEffect;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/q2;->z(Landroid/widget/EdgeEffect;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.class public Landroidx/constraintlayout/compose/s1;
.super Ljava/lang/Object;
.source "Measurer.kt"

# interfaces
.implements Landroidx/constraintlayout/core/widgets/analyzer/b$b;
.implements Landroidx/constraintlayout/compose/l0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/s1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,527:1\n1#2:528\n361#3,7:529\n33#4,6:536\n33#4,6:542\n*S KotlinDebug\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n*L\n215#1:529,7\n458#1:536,6\n465#1:542,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u000b\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\u0008\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008 \u0010!J\'\u0010&\u001a\u00020$2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010(\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010,\u001a\u00020\u00182\u0008\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008.\u0010/JR\u0010<\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u000205042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000208072\u0006\u0010:\u001a\u00020\t\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008>\u0010/J\u001a\u0010?\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008?\u0010@J3\u0010B\u001a\u00020\u0018*\u00020A2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u000205042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020807\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008D\u0010/R\u0016\u0010F\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010ER$\u0010K\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010-R\u001a\u0010P\u001a\u00020L8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010M\u001a\u0004\u0008N\u0010OR.\u0010V\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000208078\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR&\u0010W\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u0015078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010QR&\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020X078\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010Q\u001a\u0004\u0008Y\u0010SR\u001a\u0010_\u001a\u00020[8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\\\u001a\u0004\u0008]\u0010^R\u0014\u0010b\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0014\u0010c\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010aR\"\u0010j\u001a\u00020d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010f\u001a\u0004\u0008`\u0010g\"\u0004\u0008h\u0010iR\u0011\u0010m\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u0011\u0010n\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010l\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006o"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/s1;",
        "Landroidx/constraintlayout/core/widgets/analyzer/b$b;",
        "Landroidx/constraintlayout/compose/l0;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Landroidx/compose/ui/unit/e;)V",
        "Landroidx/constraintlayout/core/widgets/e$b;",
        "dimensionBehaviour",
        "",
        "dimension",
        "matchConstraintDefaultDimension",
        "measureStrategy",
        "",
        "otherDimensionResolved",
        "currentDimensionResolved",
        "rootMaxConstraint",
        "",
        "outConstraints",
        "q",
        "(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z",
        "",
        "Landroidx/constraintlayout/core/widgets/analyzer/b$a;",
        "measure",
        "",
        "g",
        "([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V",
        "Landroidx/constraintlayout/core/widgets/e;",
        "constraintWidget",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/collection/k0;",
        "p",
        "(Landroidx/constraintlayout/core/widgets/e;J)J",
        "startX",
        "startY",
        "",
        "args",
        "a",
        "(IILjava/lang/String;)Ljava/lang/String;",
        "c",
        "(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V",
        "Landroidx/constraintlayout/compose/o1;",
        "layoutReceiver",
        "d",
        "(Landroidx/constraintlayout/compose/o1;)V",
        "f",
        "()V",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/constraintlayout/compose/a0;",
        "constraintSet",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeableMap",
        "optimizationLevel",
        "Landroidx/compose/ui/unit/v;",
        "s",
        "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;Ljava/util/Map;I)J",
        "t",
        "e",
        "(J)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "r",
        "(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;Ljava/util/Map;)V",
        "b",
        "Ljava/lang/String;",
        "computedLayoutResult",
        "Landroidx/constraintlayout/compose/o1;",
        "l",
        "()Landroidx/constraintlayout/compose/o1;",
        "v",
        "layoutInformationReceiver",
        "Landroidx/constraintlayout/core/widgets/f;",
        "Landroidx/constraintlayout/core/widgets/f;",
        "n",
        "()Landroidx/constraintlayout/core/widgets/f;",
        "root",
        "Ljava/util/Map;",
        "m",
        "()Ljava/util/Map;",
        "w",
        "(Ljava/util/Map;)V",
        "placeables",
        "lastMeasures",
        "Landroidx/constraintlayout/core/state/v;",
        "i",
        "frameCache",
        "Landroidx/constraintlayout/compose/x2;",
        "Landroidx/constraintlayout/compose/x2;",
        "o",
        "()Landroidx/constraintlayout/compose/x2;",
        "state",
        "h",
        "[I",
        "widthConstraintsHolder",
        "heightConstraintsHolder",
        "",
        "j",
        "F",
        "()F",
        "u",
        "(F)V",
        "forcedScaleFactor",
        "k",
        "()I",
        "layoutCurrentWidth",
        "layoutCurrentHeight",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,527:1\n1#2:528\n361#3,7:529\n33#4,6:536\n33#4,6:542\n*S KotlinDebug\n*F\n+ 1 Measurer.kt\nandroidx/constraintlayout/compose/Measurer2\n*L\n215#1:529,7\n458#1:536,6\n465#1:542,6\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/constraintlayout/compose/o1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/constraintlayout/core/widgets/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/state/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/constraintlayout/compose/x2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/unit/e;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, ""

    .line 6
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->a:Ljava/lang/String;

    .line 8
    new-instance v0, Landroidx/constraintlayout/core/widgets/f;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/core/widgets/f;-><init>(II)V

    .line 14
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/widgets/f;->V2(Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 19
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 21
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 26
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 28
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->e:Ljava/util/Map;

    .line 33
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 35
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 38
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 40
    new-instance v0, Landroidx/constraintlayout/compose/x2;

    .line 42
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/x2;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 45
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 47
    const/4 p1, 0x2

    .line 48
    new-array v0, p1, [I

    .line 50
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->h:[I

    .line 52
    new-array p1, p1, [I

    .line 54
    iput-object p1, p0, Landroidx/constraintlayout/compose/s1;->i:[I

    .line 56
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 58
    iput p1, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 60
    return-void
.end method

.method private final g([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    aput-object v0, p1, v1

    .line 10
    iget v0, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    aput-object v0, p1, v1

    .line 19
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object p2

    .line 25
    const/4 v0, 0x2

    .line 26
    aput-object p2, p1, v0

    .line 28
    return-void
.end method

.method private final p(Landroidx/constraintlayout/core/widgets/e;J)J
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, p1, Landroidx/constraintlayout/core/widgets/n;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_4

    .line 10
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 13
    move-result v0

    .line 14
    const/high16 v1, -0x80000000

    .line 16
    const/high16 v3, 0x40000000    # 2.0f

    .line 18
    if-eqz v0, :cond_0

    .line 20
    move v0, v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    move v0, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v0, v2

    .line 31
    :goto_0
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_2

    .line 37
    move v2, v3

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->i(J)Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_3

    .line 45
    move v2, v1

    .line 46
    :cond_3
    :goto_1
    check-cast p1, Landroidx/constraintlayout/core/widgets/n;

    .line 48
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 51
    move-result v1

    .line 52
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 55
    move-result p2

    .line 56
    invoke-virtual {p1, v0, v1, v2, p2}, Landroidx/constraintlayout/core/widgets/n;->w2(IIII)V

    .line 59
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/n;->r2()I

    .line 62
    move-result p2

    .line 63
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/n;->q2()I

    .line 66
    move-result p1

    .line 67
    invoke-static {p2, p1}, Landroidx/collection/k0;->d(II)J

    .line 70
    move-result-wide p1

    .line 71
    return-wide p1

    .line 72
    :cond_4
    instance-of p1, v0, Landroidx/compose/ui/layout/e1;

    .line 74
    if-eqz p1, :cond_5

    .line 76
    move-object p1, v0

    .line 77
    check-cast p1, Landroidx/compose/ui/layout/e1;

    .line 79
    invoke-interface {p1, p2, p3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 82
    move-result-object p1

    .line 83
    iget-object p2, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 85
    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 91
    move-result p2

    .line 92
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 95
    move-result p1

    .line 96
    invoke-static {p2, p1}, Landroidx/collection/k0;->d(II)J

    .line 99
    move-result-wide p1

    .line 100
    return-wide p1

    .line 101
    :cond_5
    invoke-static {v2, v2}, Landroidx/collection/k0;->d(II)J

    .line 104
    move-result-wide p1

    .line 105
    return-wide p1
.end method

.method private final q(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/s1$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq v0, v1, :cond_9

    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq v0, v3, :cond_8

    .line 16
    const/4 v3, 0x3

    .line 17
    if-eq v0, v3, :cond_1

    .line 19
    const/4 p2, 0x4

    .line 20
    if-ne v0, p2, :cond_0

    .line 22
    aput p7, p8, v2

    .line 24
    aput p7, p8, v1

    .line 26
    return v2

    .line 27
    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 29
    new-instance p3, Ljava/lang/StringBuilder;

    .line 31
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const-string p1, " is not supported"

    .line 39
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p2

    .line 54
    :cond_1
    if-nez p6, :cond_4

    .line 56
    sget p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 58
    if-eq p4, p1, :cond_2

    .line 60
    sget p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 62
    if-ne p4, p1, :cond_3

    .line 64
    :cond_2
    sget p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 66
    if-eq p4, p1, :cond_4

    .line 68
    if-ne p3, v1, :cond_4

    .line 70
    if-eqz p5, :cond_3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move p1, v2

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    :goto_0
    move p1, v1

    .line 76
    :goto_1
    if-eqz p1, :cond_5

    .line 78
    move p3, p2

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    move p3, v2

    .line 81
    :goto_2
    aput p3, p8, v2

    .line 83
    if-eqz p1, :cond_6

    .line 85
    goto :goto_3

    .line 86
    :cond_6
    move p2, p7

    .line 87
    :goto_3
    aput p2, p8, v1

    .line 89
    if-nez p1, :cond_7

    .line 91
    return v1

    .line 92
    :cond_7
    return v2

    .line 93
    :cond_8
    aput v2, p8, v2

    .line 95
    aput p7, p8, v1

    .line 97
    return v1

    .line 98
    :cond_9
    aput p2, p8, v2

    .line 100
    aput p2, p8, v1

    .line 102
    return v2
.end method


# virtual methods
.method public a(IILjava/lang/String;)Ljava/lang/String;
    .locals 2
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/constraintlayout/compose/c3;->j(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/compose/x2;IILjava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V
    .locals 17
    .param p1    # Landroidx/constraintlayout/core/widgets/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/constraintlayout/core/widgets/analyzer/b$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v9, p1

    .line 5
    move-object/from16 v10, p2

    .line 7
    iget-object v11, v9, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 9
    iget-object v1, v0, Landroidx/constraintlayout/compose/s1;->e:Ljava/util/Map;

    .line 11
    invoke-interface {v1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    move-object v12, v1

    .line 16
    check-cast v12, [Ljava/lang/Integer;

    .line 18
    iget-object v1, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 20
    iget v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 22
    iget v3, v9, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 24
    iget v4, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 26
    const/4 v13, 0x0

    .line 27
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object v14

    .line 31
    const/4 v15, 0x1

    .line 32
    if-eqz v12, :cond_0

    .line 34
    aget-object v5, v12, v15

    .line 36
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 39
    move-result v5

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v5, v13

    .line 42
    :goto_0
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 45
    move-result v6

    .line 46
    if-ne v5, v6, :cond_1

    .line 48
    move v5, v15

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v5, v13

    .line 51
    :goto_1
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 54
    move-result v6

    .line 55
    iget-object v7, v0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 57
    invoke-virtual {v7}, Landroidx/constraintlayout/compose/x2;->W()J

    .line 60
    move-result-wide v7

    .line 61
    invoke-static {v7, v8}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 64
    move-result v7

    .line 65
    iget-object v8, v0, Landroidx/constraintlayout/compose/s1;->h:[I

    .line 67
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/compose/s1;->q(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z

    .line 70
    iget-object v1, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 72
    iget v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 74
    iget v3, v9, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 76
    iget v4, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 78
    if-eqz v12, :cond_2

    .line 80
    aget-object v5, v12, v13

    .line 82
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 85
    move-result v5

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    move v5, v13

    .line 88
    :goto_2
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 91
    move-result v6

    .line 92
    if-ne v5, v6, :cond_3

    .line 94
    move v5, v15

    .line 95
    goto :goto_3

    .line 96
    :cond_3
    move v5, v13

    .line 97
    :goto_3
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 100
    move-result v6

    .line 101
    iget-object v7, v0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 103
    invoke-virtual {v7}, Landroidx/constraintlayout/compose/x2;->W()J

    .line 106
    move-result-wide v7

    .line 107
    invoke-static {v7, v8}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 110
    move-result v7

    .line 111
    iget-object v8, v0, Landroidx/constraintlayout/compose/s1;->i:[I

    .line 113
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/compose/s1;->q(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z

    .line 116
    iget-object v1, v0, Landroidx/constraintlayout/compose/s1;->h:[I

    .line 118
    aget v2, v1, v13

    .line 120
    aget v1, v1, v15

    .line 122
    iget-object v3, v0, Landroidx/constraintlayout/compose/s1;->i:[I

    .line 124
    aget v4, v3, v13

    .line 126
    aget v3, v3, v15

    .line 128
    invoke-static {v2, v1, v4, v3}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 131
    move-result-wide v1

    .line 132
    iget v3, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 134
    sget v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 136
    if-eq v3, v4, :cond_4

    .line 138
    sget v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 140
    if-eq v3, v4, :cond_4

    .line 142
    iget-object v3, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 144
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 146
    if-ne v3, v4, :cond_4

    .line 148
    iget v3, v9, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 150
    if-nez v3, :cond_4

    .line 152
    iget-object v3, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 154
    if-ne v3, v4, :cond_4

    .line 156
    iget v3, v9, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 158
    if-eqz v3, :cond_b

    .line 160
    :cond_4
    invoke-direct {v0, v9, v1, v2}, Landroidx/constraintlayout/compose/s1;->p(Landroidx/constraintlayout/core/widgets/e;J)J

    .line 163
    move-result-wide v3

    .line 164
    invoke-virtual {v9, v13}, Landroidx/constraintlayout/core/widgets/e;->O1(Z)V

    .line 167
    const/16 v5, 0x20

    .line 169
    shr-long v5, v3, v5

    .line 171
    long-to-int v5, v5

    .line 172
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    move-result-object v6

    .line 176
    iget v7, v9, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 178
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    move-result-object v8

    .line 182
    const/4 v12, 0x0

    .line 183
    if-lez v7, :cond_5

    .line 185
    goto :goto_4

    .line 186
    :cond_5
    move-object v8, v12

    .line 187
    :goto_4
    iget v7, v9, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 189
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    move-result-object v16

    .line 193
    if-lez v7, :cond_6

    .line 195
    move-object/from16 v7, v16

    .line 197
    goto :goto_5

    .line 198
    :cond_6
    move-object v7, v12

    .line 199
    :goto_5
    invoke-static {v6, v8, v7}, Lkotlin/ranges/RangesKt;->M(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 202
    move-result-object v6

    .line 203
    check-cast v6, Ljava/lang/Number;

    .line 205
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 208
    move-result v6

    .line 209
    const-wide v7, 0xffffffffL

    .line 214
    and-long/2addr v3, v7

    .line 215
    long-to-int v3, v3

    .line 216
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    move-result-object v4

    .line 220
    iget v7, v9, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 222
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    move-result-object v8

    .line 226
    if-lez v7, :cond_7

    .line 228
    goto :goto_6

    .line 229
    :cond_7
    move-object v8, v12

    .line 230
    :goto_6
    iget v7, v9, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 232
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    move-result-object v16

    .line 236
    if-lez v7, :cond_8

    .line 238
    move-object/from16 v12, v16

    .line 240
    :cond_8
    invoke-static {v4, v8, v12}, Lkotlin/ranges/RangesKt;->M(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 243
    move-result-object v4

    .line 244
    check-cast v4, Ljava/lang/Number;

    .line 246
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 249
    move-result v4

    .line 250
    if-eq v6, v5, :cond_9

    .line 252
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 255
    move-result v5

    .line 256
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 259
    move-result v1

    .line 260
    invoke-static {v6, v6, v5, v1}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 263
    move-result-wide v1

    .line 264
    move v5, v15

    .line 265
    goto :goto_7

    .line 266
    :cond_9
    move v5, v13

    .line 267
    :goto_7
    if-eq v4, v3, :cond_a

    .line 269
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 272
    move-result v3

    .line 273
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 276
    move-result v1

    .line 277
    invoke-static {v3, v1, v4, v4}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 280
    move-result-wide v1

    .line 281
    move v5, v15

    .line 282
    :cond_a
    if-eqz v5, :cond_b

    .line 284
    invoke-direct {v0, v9, v1, v2}, Landroidx/constraintlayout/compose/s1;->p(Landroidx/constraintlayout/core/widgets/e;J)J

    .line 287
    invoke-virtual {v9, v13}, Landroidx/constraintlayout/core/widgets/e;->O1(Z)V

    .line 290
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 292
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 295
    move-result-object v2

    .line 296
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    move-result-object v1

    .line 300
    check-cast v1, Landroidx/compose/ui/layout/t2;

    .line 302
    if-eqz v1, :cond_c

    .line 304
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 307
    move-result v2

    .line 308
    goto :goto_8

    .line 309
    :cond_c
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 312
    move-result v2

    .line 313
    :goto_8
    iput v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 315
    if-eqz v1, :cond_d

    .line 317
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 320
    move-result v2

    .line 321
    goto :goto_9

    .line 322
    :cond_d
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 325
    move-result v2

    .line 326
    :goto_9
    iput v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 328
    const/high16 v2, -0x80000000

    .line 330
    if-eqz v1, :cond_e

    .line 332
    iget-object v3, v0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 334
    invoke-virtual {v3, v9}, Landroidx/constraintlayout/core/state/k;->y(Landroidx/constraintlayout/core/widgets/e;)Z

    .line 337
    move-result v3

    .line 338
    if-eqz v3, :cond_e

    .line 340
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 343
    move-result-object v3

    .line 344
    invoke-interface {v1, v3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 347
    move-result v1

    .line 348
    goto :goto_a

    .line 349
    :cond_e
    move v1, v2

    .line 350
    :goto_a
    if-eq v1, v2, :cond_f

    .line 352
    move v3, v15

    .line 353
    goto :goto_b

    .line 354
    :cond_f
    move v3, v13

    .line 355
    :goto_b
    iput-boolean v3, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->h:Z

    .line 357
    iput v1, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 359
    iget-object v1, v0, Landroidx/constraintlayout/compose/s1;->e:Ljava/util/Map;

    .line 361
    invoke-interface {v1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    move-result-object v3

    .line 365
    if-nez v3, :cond_10

    .line 367
    const/4 v3, 0x3

    .line 368
    new-array v3, v3, [Ljava/lang/Integer;

    .line 370
    aput-object v14, v3, v13

    .line 372
    aput-object v14, v3, v15

    .line 374
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 377
    move-result-object v2

    .line 378
    const/4 v4, 0x2

    .line 379
    aput-object v2, v3, v4

    .line 381
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    :cond_10
    check-cast v3, [Ljava/lang/Integer;

    .line 386
    invoke-direct {v0, v3, v10}, Landroidx/constraintlayout/compose/s1;->g([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 389
    iget v1, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 391
    iget v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 393
    if-ne v1, v2, :cond_11

    .line 395
    iget v1, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 397
    iget v2, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 399
    if-eq v1, v2, :cond_12

    .line 401
    :cond_11
    move v13, v15

    .line 402
    :cond_12
    iput-boolean v13, v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 404
    return-void
.end method

.method public final d(Landroidx/constraintlayout/compose/o1;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/compose/o1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->a:Ljava/lang/String;

    .line 7
    invoke-interface {p1, v0}, Landroidx/constraintlayout/compose/o1;->e(Ljava/lang/String;)V

    .line 10
    :cond_0
    return-void
.end method

.method protected final e(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 19
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 21
    iput p1, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 23
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 25
    const/high16 p2, -0x80000000

    .line 27
    const/high16 v0, 0x3f800000    # 1.0f

    .line 29
    if-eqz p1, :cond_2

    .line 31
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->z()I

    .line 34
    move-result p1

    .line 35
    if-ne p1, p2, :cond_0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 40
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 43
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->z()I

    .line 46
    move-result p1

    .line 47
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 49
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 52
    move-result v1

    .line 53
    if-le p1, v1, :cond_1

    .line 55
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 57
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 60
    move-result v1

    .line 61
    int-to-float v1, v1

    .line 62
    int-to-float v2, p1

    .line 63
    div-float/2addr v1, v2

    .line 64
    iput v1, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iput v0, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 69
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 71
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 74
    :cond_2
    :goto_1
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 76
    if-eqz p1, :cond_7

    .line 78
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->q()I

    .line 81
    move-result p1

    .line 82
    if-ne p1, p2, :cond_3

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 87
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 90
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->q()I

    .line 93
    move-result p1

    .line 94
    iget p2, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 96
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 99
    move-result p2

    .line 100
    if-eqz p2, :cond_4

    .line 102
    iput v0, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 104
    :cond_4
    iget-object p2, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 106
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 109
    move-result p2

    .line 110
    if-le p1, p2, :cond_5

    .line 112
    iget-object p2, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 114
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 117
    move-result p2

    .line 118
    int-to-float p2, p2

    .line 119
    int-to-float v0, p1

    .line 120
    div-float v0, p2, v0

    .line 122
    :cond_5
    iget p2, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 124
    cmpg-float p2, v0, p2

    .line 126
    if-gez p2, :cond_6

    .line 128
    iput v0, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 130
    :cond_6
    iget-object p2, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 132
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 135
    :cond_7
    :goto_2
    return-void
.end method

.method public f()V
    .locals 12

    .prologue
    .line 1
    const-string v0, "{   root: {interpolated: { left:  0,  top:  0,"

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    const-string v2, "  right:   "

    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 16
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 19
    move-result v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v2, " ,"

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    const-string v3, "  bottom:  "

    .line 39
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    iget-object v3, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 44
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 47
    move-result v3

    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string v1, " } }"

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 68
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 75
    move-result v2

    .line 76
    const/4 v3, 0x0

    .line 77
    :cond_0
    :goto_0
    const-string v4, " }"

    .line 79
    if-ge v3, v2, :cond_8

    .line 81
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v5

    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 87
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 89
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 92
    move-result-object v6

    .line 93
    instance-of v7, v6, Landroidx/compose/ui/layout/e1;

    .line 95
    const-string v8, "}, "

    .line 97
    const-string v9, ": {"

    .line 99
    const-string v10, " "

    .line 101
    if-nez v7, :cond_2

    .line 103
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/h;

    .line 105
    if-eqz v6, :cond_0

    .line 107
    new-instance v6, Ljava/lang/StringBuilder;

    .line 109
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    iget-object v7, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 114
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v6

    .line 124
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    check-cast v5, Landroidx/constraintlayout/core/widgets/h;

    .line 129
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 132
    move-result v6

    .line 133
    if-nez v6, :cond_1

    .line 135
    const-string v6, " type: \'hGuideline\', "

    .line 137
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    goto :goto_1

    .line 141
    :cond_1
    const-string v6, " type: \'vGuideline\', "

    .line 143
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    :goto_1
    const-string v6, " interpolated: "

    .line 148
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    new-instance v6, Ljava/lang/StringBuilder;

    .line 153
    const-string v7, " { left: "

    .line 155
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 161
    move-result v7

    .line 162
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    const-string v7, ", top: "

    .line 167
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->p0()I

    .line 173
    move-result v7

    .line 174
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    const-string v7, ", right: "

    .line 179
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 185
    move-result v7

    .line 186
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 189
    move-result v9

    .line 190
    add-int/2addr v9, v7

    .line 191
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 194
    const-string v7, ", bottom: "

    .line 196
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->p0()I

    .line 202
    move-result v7

    .line 203
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 206
    move-result v5

    .line 207
    add-int/2addr v5, v7

    .line 208
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 211
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    move-result-object v4

    .line 218
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    goto/16 :goto_0

    .line 226
    :cond_2
    iget-object v4, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 228
    const/4 v7, 0x0

    .line 229
    if-nez v4, :cond_5

    .line 231
    move-object v4, v6

    .line 232
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 234
    invoke-static {v4}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 237
    move-result-object v11

    .line 238
    if-nez v11, :cond_3

    .line 240
    invoke-static {v4}, Landroidx/constraintlayout/compose/y;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 243
    move-result-object v11

    .line 244
    :cond_3
    if-eqz v11, :cond_4

    .line 246
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 249
    move-result-object v4

    .line 250
    goto :goto_2

    .line 251
    :cond_4
    move-object v4, v7

    .line 252
    :goto_2
    iput-object v4, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 254
    :cond_5
    iget-object v4, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 256
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 258
    invoke-static {v6}, Landroidx/constraintlayout/compose/t1;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/String;

    .line 261
    move-result-object v6

    .line 262
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    move-result-object v4

    .line 266
    check-cast v4, Landroidx/constraintlayout/core/state/v;

    .line 268
    if-eqz v4, :cond_6

    .line 270
    iget-object v4, v4, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 272
    if-eqz v4, :cond_6

    .line 274
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 276
    :cond_6
    if-nez v7, :cond_7

    .line 278
    goto/16 :goto_0

    .line 280
    :cond_7
    new-instance v4, Ljava/lang/StringBuilder;

    .line 282
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 285
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 287
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    move-result-object v4

    .line 297
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    const-string v4, " interpolated : "

    .line 302
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    const/4 v4, 0x1

    .line 306
    invoke-virtual {v7, v0, v4}, Landroidx/constraintlayout/core/state/v;->v(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 309
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    goto/16 :goto_0

    .line 314
    :cond_8
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    move-result-object v0

    .line 321
    iput-object v0, p0, Landroidx/constraintlayout/compose/s1;->a:Ljava/lang/String;

    .line 323
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 325
    if-eqz v1, :cond_9

    .line 327
    invoke-interface {v1, v0}, Landroidx/constraintlayout/compose/o1;->e(Ljava/lang/String;)V

    .line 330
    :cond_9
    return-void
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 3
    return v0
.end method

.method protected final i()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/state/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected final l()Landroidx/constraintlayout/compose/o1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    return-object v0
.end method

.method protected final m()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method protected final n()Landroidx/constraintlayout/core/widgets/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    return-object v0
.end method

.method protected final o()Landroidx/constraintlayout/compose/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 3
    return-object v0
.end method

.method public final r(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;Ljava/util/Map;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2$a;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p3, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 3
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 5
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result p3

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p3, :cond_1

    .line 12
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 14
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 17
    move-result-object p3

    .line 18
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 21
    move-result v1

    .line 22
    move v2, v0

    .line 23
    :goto_0
    if-ge v2, v1, :cond_1

    .line 25
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 31
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 34
    move-result-object v4

    .line 35
    instance-of v5, v4, Landroidx/compose/ui/layout/e1;

    .line 37
    if-eqz v5, :cond_0

    .line 39
    new-instance v5, Landroidx/constraintlayout/core/state/v;

    .line 41
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 43
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/v;->E()Landroidx/constraintlayout/core/state/v;

    .line 46
    move-result-object v3

    .line 47
    invoke-direct {v5, v3}, Landroidx/constraintlayout/core/state/v;-><init>(Landroidx/constraintlayout/core/state/v;)V

    .line 50
    iget-object v3, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 52
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 54
    invoke-static {v4}, Landroidx/constraintlayout/compose/t1;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/String;

    .line 57
    move-result-object v4

    .line 58
    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 67
    move-result p3

    .line 68
    :goto_1
    if-ge v0, p3, :cond_4

    .line 70
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/compose/ui/layout/e1;

    .line 76
    iget-object v2, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 78
    invoke-static {v1}, Landroidx/constraintlayout/compose/t1;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/String;

    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    move-result-object v2

    .line 86
    move-object v5, v2

    .line 87
    check-cast v5, Landroidx/constraintlayout/core/state/v;

    .line 89
    if-nez v5, :cond_2

    .line 91
    :goto_2
    move-object v3, p1

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    iget-object v2, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 95
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    move-object v4, v1

    .line 100
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 102
    if-nez v4, :cond_3

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/4 v9, 0x0

    .line 106
    const-wide/16 v6, 0x0

    .line 108
    const/4 v8, 0x4

    .line 109
    move-object v3, p1

    .line 110
    invoke-static/range {v3 .. v9}, Landroidx/constraintlayout/compose/u;->D(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/constraintlayout/core/state/v;JILjava/lang/Object;)V

    .line 113
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 115
    move-object p1, v3

    .line 116
    goto :goto_1

    .line 117
    :cond_4
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 119
    if-eqz p1, :cond_5

    .line 121
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->t()Landroidx/constraintlayout/compose/n1;

    .line 124
    move-result-object p1

    .line 125
    goto :goto_4

    .line 126
    :cond_5
    const/4 p1, 0x0

    .line 127
    :goto_4
    sget-object p2, Landroidx/constraintlayout/compose/n1;->BOUNDS:Landroidx/constraintlayout/compose/n1;

    .line 129
    if-ne p1, p2, :cond_6

    .line 131
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->f()V

    .line 134
    :cond_6
    return-void
.end method

.method public final s(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;Ljava/util/Map;I)J
    .locals 10
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/constraintlayout/compose/a0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;I)J"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p6

    .line 3
    iput-object v1, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 5
    invoke-interface {p5}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 14
    move-result p3

    .line 15
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 18
    move-result p1

    .line 19
    invoke-static {p3, p1}, Landroidx/compose/ui/unit/w;->a(II)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1

    .line 24
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 26
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 35
    move-result v2

    .line 36
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 39
    move-result-object v2

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 48
    move-result v3

    .line 49
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 52
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->L(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 55
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 57
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 63
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 66
    move-result v2

    .line 67
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 70
    move-result-object v2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 75
    move-result-object v2

    .line 76
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 79
    move-result v3

    .line 80
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 83
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->H(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 86
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 88
    iget-object v1, v1, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 90
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/a;->Y()Landroidx/constraintlayout/core/state/e;

    .line 93
    move-result-object v1

    .line 94
    iget-object v2, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 96
    iget-object v3, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 98
    const/4 v4, 0x0

    .line 99
    invoke-virtual {v1, v2, v3, v4}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 102
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 104
    iget-object v1, v1, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 106
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/a;->G()Landroidx/constraintlayout/core/state/e;

    .line 109
    move-result-object v1

    .line 110
    iget-object v2, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 112
    iget-object v3, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 114
    const/4 v5, 0x1

    .line 115
    invoke-virtual {v1, v2, v3, v5}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 118
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 120
    invoke-virtual {v1, p1, p2}, Landroidx/constraintlayout/compose/x2;->Y(J)V

    .line 123
    iget-object v1, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 125
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 127
    if-ne p3, v2, :cond_3

    .line 129
    move v4, v5

    .line 130
    :cond_3
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/state/k;->J(Z)V

    .line 133
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/s1;->t()V

    .line 136
    invoke-interface/range {p4 .. p5}, Landroidx/constraintlayout/compose/a0;->m(Ljava/util/List;)Z

    .line 139
    move-result p3

    .line 140
    if-eqz p3, :cond_4

    .line 142
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 144
    invoke-virtual {p3}, Landroidx/constraintlayout/core/state/k;->D()V

    .line 147
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 149
    invoke-interface {p4, p3, p5}, Landroidx/constraintlayout/compose/a0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 152
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 154
    invoke-static {p3, p5}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 157
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 159
    iget-object p4, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 161
    invoke-virtual {p3, p4}, Landroidx/constraintlayout/core/state/k;->a(Landroidx/constraintlayout/core/widgets/f;)V

    .line 164
    goto :goto_2

    .line 165
    :cond_4
    iget-object p3, p0, Landroidx/constraintlayout/compose/s1;->g:Landroidx/constraintlayout/compose/x2;

    .line 167
    invoke-static {p3, p5}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 170
    :goto_2
    invoke-virtual/range {p0 .. p2}, Landroidx/constraintlayout/compose/s1;->e(J)V

    .line 173
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 175
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/f;->b3()V

    .line 178
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 180
    move/from16 p2, p7

    .line 182
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/f;->W2(I)V

    .line 185
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 187
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/f;->I2()I

    .line 190
    move-result v1

    .line 191
    const/4 v6, 0x0

    .line 192
    const/4 v7, 0x0

    .line 193
    const/4 v2, 0x0

    .line 194
    const/4 v3, 0x0

    .line 195
    const/4 v4, 0x0

    .line 196
    const/4 v5, 0x0

    .line 197
    const/4 v8, 0x0

    .line 198
    const/4 v9, 0x0

    .line 199
    invoke-virtual/range {v0 .. v9}, Landroidx/constraintlayout/core/widgets/f;->R2(IIIIIIIII)J

    .line 202
    iget-object p1, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 204
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 207
    move-result p1

    .line 208
    iget-object p2, p0, Landroidx/constraintlayout/compose/s1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 210
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 213
    move-result p2

    .line 214
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->a(II)J

    .line 217
    move-result-wide p1

    .line 218
    return-wide p1
.end method

.method public final t()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->e:Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/s1;->f:Ljava/util/Map;

    .line 13
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 16
    return-void
.end method

.method public final u(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/compose/s1;->j:F

    .line 3
    return-void
.end method

.method protected final v(Landroidx/constraintlayout/compose/o1;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/o1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/s1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    return-void
.end method

.method protected final w(Ljava/util/Map;)V
    .locals 0
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/ui/layout/t2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/s1;->d:Ljava/util/Map;

    .line 3
    return-void
.end method

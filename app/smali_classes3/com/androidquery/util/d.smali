.class public interface abstract Lcom/androidquery/util/d;
.super Ljava/lang/Object;
.source "Constants.java"


# static fields
.field public static final A:F = 3.4028235E38f

.field public static final B:Ljava/lang/String;

.field public static final C:Ljava/lang/String;

.field public static final D:Ljava/lang/String;

.field public static final E:Ljava/lang/String;

.field public static final F:Ljava/lang/String;

.field public static final G:Ljava/lang/String;

.field public static final H:Ljava/lang/String;

.field public static final I:Ljava/lang/String;

.field public static final J:Ljava/lang/String;

.field public static final K:Ljava/lang/String;

.field public static final L:Ljava/lang/String;

.field public static final M:Ljava/lang/String;

.field public static final N:I

.field public static final a:Ljava/lang/String;

.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x1000000

.field public static final e:I = 0x10000

.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:I = -0x1

.field public static final j:I = -0x2

.field public static final k:I = -0x3

.field public static final l:I = -0x1

.field public static final m:I = -0x2

.field public static final n:I = -0x3

.field public static final o:I = 0x0

.field public static final p:I = 0x1

.field public static final q:I = 0x0

.field public static final r:I = 0x1

.field public static final s:I = 0x2

.field public static final t:I = 0x3

.field public static final u:I = 0x4

.field public static final v:I = 0x40ff0001

.field public static final w:I = 0x40ff0002

.field public static final x:I = 0x40ff0003

.field public static final y:I = 0x40ff0004

.field public static final z:F = 3.4028235E38f


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "0.25.9"

    sput-object v0, Lcom/androidquery/util/d;->a:Ljava/lang/String;

    const-string v0, "aq.account"

    sput-object v0, Lcom/androidquery/util/d;->B:Ljava/lang/String;

    const-string v0, "g.reader"

    sput-object v0, Lcom/androidquery/util/d;->C:Ljava/lang/String;

    const-string v0, "g.lh2"

    sput-object v0, Lcom/androidquery/util/d;->D:Ljava/lang/String;

    const-string v0, "g.wise"

    sput-object v0, Lcom/androidquery/util/d;->E:Ljava/lang/String;

    const-string v0, "g.writely"

    sput-object v0, Lcom/androidquery/util/d;->F:Ljava/lang/String;

    const-string v0, "g.youtube"

    sput-object v0, Lcom/androidquery/util/d;->G:Ljava/lang/String;

    const-string v0, "g.analytics"

    sput-object v0, Lcom/androidquery/util/d;->H:Ljava/lang/String;

    const-string v0, "g.blogger"

    sput-object v0, Lcom/androidquery/util/d;->I:Ljava/lang/String;

    const-string v0, "g.cl"

    sput-object v0, Lcom/androidquery/util/d;->J:Ljava/lang/String;

    const-string v0, "g.cp"

    sput-object v0, Lcom/androidquery/util/d;->K:Ljava/lang/String;

    const-string v0, "g.local"

    sput-object v0, Lcom/androidquery/util/d;->L:Ljava/lang/String;

    const-string v0, "%entity"

    sput-object v0, Lcom/androidquery/util/d;->M:Ljava/lang/String;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    sput v0, Lcom/androidquery/util/d;->N:I

    .line 5
    return-void
.end method

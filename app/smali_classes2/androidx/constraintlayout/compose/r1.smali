.class public Landroidx/constraintlayout/compose/r1;
.super Ljava/lang/Object;
.source "ConstraintLayout.kt"

# interfaces
.implements Landroidx/constraintlayout/core/widgets/analyzer/b$b;
.implements Landroidx/constraintlayout/compose/l0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/r1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2303:1\n1#2:2304\n361#3,7:2305\n33#4,6:2312\n33#4,4:2318\n38#4:2324\n33#4,4:2331\n38#4:2377\n288#5,2:2322\n1225#6,6:2325\n149#7:2335\n149#7:2372\n71#8:2336\n68#8,6:2337\n74#8:2371\n78#8:2376\n79#9,6:2343\n86#9,4:2358\n90#9,2:2368\n94#9:2375\n368#10,9:2349\n377#10:2370\n378#10,2:2373\n4034#11,6:2362\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n*L\n1752#1:2305,7\n1989#1:2312,6\n1996#1:2318,4\n1996#1:2324\n2129#1:2331,4\n2129#1:2377\n2000#1:2322,2\n2078#1:2325,6\n2145#1:2335\n2156#1:2372\n2154#1:2336\n2154#1:2337,6\n2154#1:2371\n2154#1:2376\n2154#1:2343,6\n2154#1:2358,4\n2154#1:2368,2\n2154#1:2375\n2154#1:2349,9\n2154#1:2370\n2154#1:2373,2\n2154#1:2362,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Replace with Measurer2 instead for proper Measure/Layout handling."
    replaceWith = .subannotation Lkotlin/ReplaceWith;
        expression = "Measurer2"
        imports = {}
    .end subannotation
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\u0008\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008 \u0010!J&\u0010&\u001a\u00020$2\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0008\u0008\u0002\u0010%\u001a\u00020$H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008&\u0010\'J3\u0010,\u001a\u00020+2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0(j\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"`)H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\'\u00101\u001a\u00020\"2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u00081\u00102J\u001f\u00103\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020\u00182\u0008\u00106\u001a\u0004\u0018\u000105\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00089\u0010:J>\u0010D\u001a\u00020C2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020@0?2\u0006\u0010B\u001a\u00020\t\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008D\u0010EJ\u000f\u0010F\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008F\u0010:J\u001a\u0010G\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008G\u0010HJ\u001f\u0010J\u001a\u00020\u0018*\u00020I2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020@0?\u00a2\u0006\u0004\u0008J\u0010KJ\u000f\u0010L\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008L\u0010:J\u001b\u0010P\u001a\u00020\u0018*\u00020M2\u0006\u0010O\u001a\u00020NH\u0007\u00a2\u0006\u0004\u0008P\u0010QJ\u0019\u0010S\u001a\u00020\u0018*\u00020R2\u0006\u0010O\u001a\u00020N\u00a2\u0006\u0004\u0008S\u0010TJ\u000f\u0010U\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008U\u0010VJ\u0015\u0010W\u001a\u00020\u00182\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008W\u0010XR\u0016\u0010Z\u001a\u00020\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010YR$\u0010_\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010[\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u00108R\u001a\u0010d\u001a\u00020`8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u00083\u0010a\u001a\u0004\u0008b\u0010cR&\u0010j\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020f0e8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u00087\u0010g\u001a\u0004\u0008h\u0010iR&\u0010k\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u00150e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010gR&\u0010n\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020l0e8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010g\u001a\u0004\u0008m\u0010iR\u001a\u0010s\u001a\u00020o8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010p\u001a\u0004\u0008q\u0010rR\u0014\u0010u\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010tR\u0014\u0010v\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010tR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010w\u001a\u0004\u0008x\u0010y\"\u0004\u0008z\u0010{R\'\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00020}0|j\u0008\u0012\u0004\u0012\u00020}`~8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u007fR\u0014\u0010\u0083\u0001\u001a\u00020\t8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0081\u0001\u0010\u0082\u0001R\u0014\u0010\u0085\u0001\u001a\u00020\t8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0084\u0001\u0010\u0082\u0001\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u0086\u0001"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/r1;",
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
        "w",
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
        "v",
        "(Landroidx/constraintlayout/core/widgets/e;J)J",
        "",
        "str",
        "Landroidx/compose/ui/graphics/h2;",
        "defaultColor",
        "k",
        "(Ljava/lang/String;J)J",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "params",
        "Landroidx/compose/ui/text/v4;",
        "u",
        "(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;",
        "startX",
        "startY",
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
        "optimizationLevel",
        "Landroidx/compose/ui/unit/v;",
        "z",
        "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;I)J",
        "A",
        "e",
        "(J)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "y",
        "(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;)V",
        "b",
        "Landroidx/compose/foundation/layout/h0;",
        "",
        "forcedScaleFactor",
        "i",
        "(Landroidx/compose/foundation/layout/h0;FLandroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "j",
        "(Landroidx/compose/ui/graphics/drawscope/f;F)V",
        "h",
        "(Landroidx/compose/runtime/h0;I)V",
        "x",
        "(Landroidx/constraintlayout/compose/a0;)V",
        "Ljava/lang/String;",
        "computedLayoutResult",
        "Landroidx/constraintlayout/compose/o1;",
        "q",
        "()Landroidx/constraintlayout/compose/o1;",
        "C",
        "layoutInformationReceiver",
        "Landroidx/constraintlayout/core/widgets/f;",
        "Landroidx/constraintlayout/core/widgets/f;",
        "s",
        "()Landroidx/constraintlayout/core/widgets/f;",
        "root",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "Ljava/util/Map;",
        "r",
        "()Ljava/util/Map;",
        "placeables",
        "lastMeasures",
        "Landroidx/constraintlayout/core/state/v;",
        "n",
        "frameCache",
        "Landroidx/constraintlayout/compose/x2;",
        "Landroidx/constraintlayout/compose/x2;",
        "t",
        "()Landroidx/constraintlayout/compose/x2;",
        "state",
        "[I",
        "widthConstraintsHolder",
        "heightConstraintsHolder",
        "F",
        "m",
        "()F",
        "B",
        "(F)V",
        "Ljava/util/ArrayList;",
        "Landroidx/constraintlayout/core/state/b$a;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "designElements",
        "p",
        "()I",
        "layoutCurrentWidth",
        "o",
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
        "SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2303:1\n1#2:2304\n361#3,7:2305\n33#4,6:2312\n33#4,4:2318\n38#4:2324\n33#4,4:2331\n38#4:2377\n288#5,2:2322\n1225#6,6:2325\n149#7:2335\n149#7:2372\n71#8:2336\n68#8,6:2337\n74#8:2371\n78#8:2376\n79#9,6:2343\n86#9,4:2358\n90#9,2:2368\n94#9:2375\n368#10,9:2349\n377#10:2370\n378#10,2:2373\n4034#11,6:2362\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Measurer\n*L\n1752#1:2305,7\n1989#1:2312,6\n1996#1:2318,4\n1996#1:2324\n2129#1:2331,4\n2129#1:2377\n2000#1:2322,2\n2078#1:2325,6\n2145#1:2335\n2156#1:2372\n2154#1:2336\n2154#1:2337,6\n2154#1:2371\n2154#1:2376\n2154#1:2343,6\n2154#1:2358,4\n2154#1:2368,2\n2154#1:2375\n2154#1:2349,9\n2154#1:2370\n2154#1:2373,2\n2154#1:2362,6\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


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

.field private final d:Ljava/util/Map;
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
            "Landroidx/compose/ui/layout/e1;",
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

.field private k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/state/b$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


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
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->a:Ljava/lang/String;

    .line 8
    new-instance v0, Landroidx/constraintlayout/core/widgets/f;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/core/widgets/f;-><init>(II)V

    .line 14
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/widgets/f;->V2(Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 19
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 21
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

    .line 26
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 28
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->e:Ljava/util/Map;

    .line 33
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 35
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 38
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 40
    new-instance v0, Landroidx/constraintlayout/compose/x2;

    .line 42
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/x2;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 45
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 47
    const/4 p1, 0x2

    .line 48
    new-array v0, p1, [I

    .line 50
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->h:[I

    .line 52
    new-array p1, p1, [I

    .line 54
    iput-object p1, p0, Landroidx/constraintlayout/compose/r1;->i:[I

    .line 56
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 58
    iput p1, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 60
    new-instance p1, Ljava/util/ArrayList;

    .line 62
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 65
    iput-object p1, p0, Landroidx/constraintlayout/compose/r1;->k:Ljava/util/ArrayList;

    .line 67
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

.method private final k(Ljava/lang/String;J)J
    .locals 4

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x0

    .line 5
    const/16 v2, 0x23

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {p1, v2, v3, v0, v1}, Lkotlin/text/StringsKt;->A5(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    const-string v0, "this as java.lang.String).substring(startIndex)"

    .line 21
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x6

    .line 29
    if-ne v0, v1, :cond_0

    .line 31
    const-string v0, "FF"

    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    :cond_0
    const/16 v0, 0x10

    .line 39
    :try_start_0
    invoke-static {p1, v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    .line 42
    move-result-wide v0

    .line 43
    long-to-int p1, v0

    .line 44
    invoke-static {p1}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 47
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return-wide p1

    .line 49
    :catch_0
    :cond_1
    return-wide p2
.end method

.method static l(Landroidx/constraintlayout/compose/r1;Ljava/lang/String;JILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 15
    move-result-wide p2

    .line 16
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/r1;->k(Ljava/lang/String;J)J

    .line 19
    move-result-wide p0

    .line 20
    return-wide p0

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string p1, "Super calls with default arguments not supported in this target, function: getColor-wrIjXm8"

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p0
.end method

.method private final u(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/compose/ui/text/v4;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    const-string v1, "size"

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/String;

    .line 11
    sget-object v2, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    .line 19
    move-result-wide v2

    .line 20
    if-eqz v1, :cond_0

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 25
    move-result v1

    .line 26
    const-wide v2, 0x100000000L

    .line 31
    invoke-static {v2, v3, v1}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 34
    move-result-wide v2

    .line 35
    :cond_0
    move-wide v7, v2

    .line 36
    const-string v1, "color"

    .line 38
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    move-object v2, v0

    .line 43
    check-cast v2, Ljava/lang/String;

    .line 45
    const/4 v5, 0x2

    .line 46
    const/4 v6, 0x0

    .line 47
    const-wide/16 v3, 0x0

    .line 49
    move-object/from16 v1, p0

    .line 51
    invoke-static/range {v1 .. v6}, Landroidx/constraintlayout/compose/r1;->l(Landroidx/constraintlayout/compose/r1;Ljava/lang/String;JILjava/lang/Object;)J

    .line 54
    move-result-wide v5

    .line 55
    new-instance v4, Landroidx/compose/ui/text/v4;

    .line 57
    const v34, 0xfffffc

    .line 60
    const/16 v35, 0x0

    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v10, 0x0

    .line 64
    const/4 v11, 0x0

    .line 65
    const/4 v12, 0x0

    .line 66
    const/4 v13, 0x0

    .line 67
    const-wide/16 v14, 0x0

    .line 69
    const/16 v16, 0x0

    .line 71
    const/16 v17, 0x0

    .line 73
    const/16 v18, 0x0

    .line 75
    const-wide/16 v19, 0x0

    .line 77
    const/16 v21, 0x0

    .line 79
    const/16 v22, 0x0

    .line 81
    const/16 v23, 0x0

    .line 83
    const/16 v24, 0x0

    .line 85
    const/16 v25, 0x0

    .line 87
    const-wide/16 v26, 0x0

    .line 89
    const/16 v28, 0x0

    .line 91
    const/16 v29, 0x0

    .line 93
    const/16 v30, 0x0

    .line 95
    const/16 v31, 0x0

    .line 97
    const/16 v32, 0x0

    .line 99
    const/16 v33, 0x0

    .line 101
    invoke-direct/range {v4 .. v35}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 104
    return-object v4
.end method

.method private final v(Landroidx/constraintlayout/core/widgets/e;J)J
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
    iget-object p2, p0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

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

.method private final w(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/r1$a;->a:[I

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
.method public final A()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->e:Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 13
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 16
    return-void
.end method

.method public final B(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 3
    return-void
.end method

.method protected final C(Landroidx/constraintlayout/compose/o1;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/o1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    return-void
.end method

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
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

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
    iget-object v1, v0, Landroidx/constraintlayout/compose/r1;->e:Ljava/util/Map;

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
    iget-object v7, v0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 57
    invoke-virtual {v7}, Landroidx/constraintlayout/compose/x2;->W()J

    .line 60
    move-result-wide v7

    .line 61
    invoke-static {v7, v8}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 64
    move-result v7

    .line 65
    iget-object v8, v0, Landroidx/constraintlayout/compose/r1;->h:[I

    .line 67
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/compose/r1;->w(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z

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
    iget-object v7, v0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 103
    invoke-virtual {v7}, Landroidx/constraintlayout/compose/x2;->W()J

    .line 106
    move-result-wide v7

    .line 107
    invoke-static {v7, v8}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 110
    move-result v7

    .line 111
    iget-object v8, v0, Landroidx/constraintlayout/compose/r1;->i:[I

    .line 113
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/compose/r1;->w(Landroidx/constraintlayout/core/widgets/e$b;IIIZZI[I)Z

    .line 116
    iget-object v1, v0, Landroidx/constraintlayout/compose/r1;->h:[I

    .line 118
    aget v2, v1, v13

    .line 120
    aget v1, v1, v15

    .line 122
    iget-object v3, v0, Landroidx/constraintlayout/compose/r1;->i:[I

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
    invoke-direct {v0, v9, v1, v2}, Landroidx/constraintlayout/compose/r1;->v(Landroidx/constraintlayout/core/widgets/e;J)J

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
    invoke-direct {v0, v9, v1, v2}, Landroidx/constraintlayout/compose/r1;->v(Landroidx/constraintlayout/core/widgets/e;J)J

    .line 287
    invoke-virtual {v9, v13}, Landroidx/constraintlayout/core/widgets/e;->O1(Z)V

    .line 290
    :cond_b
    iget-object v1, v0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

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
    iget-object v3, v0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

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
    iget-object v1, v0, Landroidx/constraintlayout/compose/r1;->e:Ljava/util/Map;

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
    invoke-direct {v0, v3, v10}, Landroidx/constraintlayout/compose/r1;->g([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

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
    iput-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->a:Ljava/lang/String;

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
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 19
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 21
    iput p1, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 23
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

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
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 40
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 43
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->z()I

    .line 46
    move-result p1

    .line 47
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 49
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 52
    move-result v1

    .line 53
    if-le p1, v1, :cond_1

    .line 55
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iput v1, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iput v0, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 69
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 71
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 74
    :cond_2
    :goto_1
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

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
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 87
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 90
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->q()I

    .line 93
    move-result p1

    .line 94
    iget p2, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 96
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 99
    move-result p2

    .line 100
    if-eqz p2, :cond_4

    .line 102
    iput v0, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 104
    :cond_4
    iget-object p2, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 106
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 109
    move-result p2

    .line 110
    if-le p1, p2, :cond_5

    .line 112
    iget-object p2, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iget p2, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 124
    cmpg-float p2, v0, p2

    .line 126
    if-gez p2, :cond_6

    .line 128
    iput v0, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 130
    :cond_6
    iget-object p2, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iget-object v2, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iget-object v3, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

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
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 256
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    move-result-object v4

    .line 260
    check-cast v4, Landroidx/constraintlayout/core/state/v;

    .line 262
    if-eqz v4, :cond_6

    .line 264
    iget-object v4, v4, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 266
    if-eqz v4, :cond_6

    .line 268
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 270
    :cond_6
    if-nez v7, :cond_7

    .line 272
    goto/16 :goto_0

    .line 274
    :cond_7
    new-instance v4, Ljava/lang/StringBuilder;

    .line 276
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 279
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 281
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    const-string v4, " interpolated : "

    .line 296
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    const/4 v4, 0x1

    .line 300
    invoke-virtual {v7, v0, v4}, Landroidx/constraintlayout/core/state/v;->v(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 303
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    goto/16 :goto_0

    .line 308
    :cond_8
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    move-result-object v0

    .line 315
    iput-object v0, p0, Landroidx/constraintlayout/compose/r1;->a:Ljava/lang/String;

    .line 317
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 319
    if-eqz v1, :cond_9

    .line 321
    invoke-interface {v1, v0}, Landroidx/constraintlayout/compose/o1;->e(Ljava/lang/String;)V

    .line 324
    :cond_9
    return-void
.end method

.method public final h(Landroidx/compose/runtime/h0;I)V
    .locals 27
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    const v2, 0x685d849a

    .line 8
    move-object/from16 v3, p1

    .line 10
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v12

    .line 14
    and-int/lit8 v3, v1, 0x6

    .line 16
    const/4 v4, 0x2

    .line 17
    if-nez v3, :cond_1

    .line 19
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v3, v4

    .line 28
    :goto_0
    or-int/2addr v3, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v3, v1

    .line 31
    :goto_1
    and-int/lit8 v5, v3, 0x3

    .line 33
    if-ne v5, v4, :cond_3

    .line 35
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->n()Z

    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 45
    goto/16 :goto_d

    .line 47
    :cond_3
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_4

    .line 53
    const/4 v4, -0x1

    .line 54
    const-string v5, "androidx.constraintlayout.compose.Measurer.createDesignElements (ConstraintLayout.kt:2127)"

    .line 56
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_4
    iget-object v2, v0, Landroidx/constraintlayout/compose/r1;->k:Ljava/util/ArrayList;

    .line 61
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 64
    move-result v15

    .line 65
    const/4 v13, 0x0

    .line 66
    move v14, v13

    .line 67
    :goto_3
    if-ge v14, v15, :cond_14

    .line 69
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Landroidx/constraintlayout/core/state/b$a;

    .line 75
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->a()Ljava/lang/String;

    .line 78
    move-result-object v4

    .line 79
    sget-object v5, Landroidx/constraintlayout/compose/k0;->a:Landroidx/constraintlayout/compose/k0;

    .line 81
    invoke-virtual {v5}, Landroidx/constraintlayout/compose/k0;->b()Ljava/util/HashMap;

    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->c()Ljava/lang/String;

    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v5

    .line 93
    check-cast v5, Lkotlin/jvm/functions/Function4;

    .line 95
    if-eqz v5, :cond_5

    .line 97
    const v6, -0xc70c646

    .line 100
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 103
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 106
    move-result-object v3

    .line 107
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    move-result-object v6

    .line 111
    invoke-interface {v5, v4, v3, v12, v6}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 117
    move/from16 v25, v13

    .line 119
    move/from16 v23, v14

    .line 121
    move/from16 v24, v15

    .line 123
    goto/16 :goto_c

    .line 125
    :cond_5
    const v5, -0xc6ea7e5

    .line 128
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 131
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->c()Ljava/lang/String;

    .line 134
    move-result-object v5

    .line 135
    if-eqz v5, :cond_6

    .line 137
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 140
    move-result v6

    .line 141
    const/16 v7, 0x8

    .line 143
    const-string v8, "backgroundColor"

    .line 145
    const-string v9, "text"

    .line 147
    sparse-switch v6, :sswitch_data_0

    .line 150
    :cond_6
    :goto_4
    move/from16 v25, v13

    .line 152
    move/from16 v23, v14

    .line 154
    move/from16 v24, v15

    .line 156
    goto/16 :goto_a

    .line 158
    :sswitch_0
    const-string v3, "image"

    .line 160
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    move-result v3

    .line 164
    if-nez v3, :cond_7

    .line 166
    goto :goto_4

    .line 167
    :cond_7
    const v3, -0xc500d9d

    .line 170
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 173
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 175
    invoke-static {v3, v4}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 178
    move-result-object v5

    .line 179
    const v3, 0x108003f

    .line 182
    const/4 v4, 0x6

    .line 183
    invoke-static {v3, v12, v4}, Lw0/e;->c(ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/painter/e;

    .line 186
    move-result-object v3

    .line 187
    const/4 v8, 0x0

    .line 188
    const/4 v9, 0x0

    .line 189
    const-string v4, "Placeholder Image"

    .line 191
    const/4 v6, 0x0

    .line 192
    const/4 v7, 0x0

    .line 193
    const/16 v11, 0x30

    .line 195
    move-object/from16 v19, v12

    .line 197
    const/16 v12, 0x78

    .line 199
    move-object/from16 v10, v19

    .line 201
    invoke-static/range {v3 .. v12}, Landroidx/compose/foundation/v3;->d(Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/runtime/h0;II)V

    .line 204
    move-object v12, v10

    .line 205
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 208
    move/from16 v25, v13

    .line 210
    move/from16 v23, v14

    .line 212
    move/from16 v24, v15

    .line 214
    goto/16 :goto_b

    .line 216
    :sswitch_1
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    move-result v5

    .line 220
    if-nez v5, :cond_8

    .line 222
    goto :goto_4

    .line 223
    :cond_8
    const v5, -0xc5a950a

    .line 226
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 229
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    move-result-object v5

    .line 237
    check-cast v5, Ljava/lang/String;

    .line 239
    if-nez v5, :cond_9

    .line 241
    goto :goto_5

    .line 242
    :cond_9
    move-object v9, v5

    .line 243
    :goto_5
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 245
    invoke-static {v5, v4}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 248
    move-result-object v4

    .line 249
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 252
    move-result-object v3

    .line 253
    invoke-direct {v0, v3}, Landroidx/constraintlayout/compose/r1;->u(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;

    .line 256
    move-result-object v5

    .line 257
    const/4 v10, 0x0

    .line 258
    const/4 v11, 0x0

    .line 259
    const/4 v6, 0x0

    .line 260
    const/4 v7, 0x0

    .line 261
    const/4 v8, 0x0

    .line 262
    move-object v3, v9

    .line 263
    const/4 v9, 0x0

    .line 264
    move/from16 v16, v13

    .line 266
    const/4 v13, 0x0

    .line 267
    move/from16 v17, v14

    .line 269
    const/16 v14, 0x1f8

    .line 271
    move/from16 p1, v15

    .line 273
    move/from16 v15, v16

    .line 275
    move/from16 v23, v17

    .line 277
    invoke-static/range {v3 .. v14}, Landroidx/compose/foundation/text/y1;->C(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V

    .line 280
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 283
    :goto_6
    move/from16 v24, p1

    .line 285
    move/from16 v25, v15

    .line 287
    goto/16 :goto_b

    .line 289
    :sswitch_2
    move/from16 v23, v14

    .line 291
    move/from16 p1, v15

    .line 293
    move v15, v13

    .line 294
    const-string v6, "box"

    .line 296
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    move-result v5

    .line 300
    if-nez v5, :cond_a

    .line 302
    :goto_7
    move/from16 v24, p1

    .line 304
    move/from16 v25, v15

    .line 306
    goto/16 :goto_a

    .line 308
    :cond_a
    const v5, -0xc63dab8

    .line 311
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 314
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 317
    move-result-object v5

    .line 318
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    move-result-object v5

    .line 322
    check-cast v5, Ljava/lang/String;

    .line 324
    if-nez v5, :cond_b

    .line 326
    const-string v5, ""

    .line 328
    :cond_b
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 331
    move-result-object v6

    .line 332
    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    move-result-object v6

    .line 336
    check-cast v6, Ljava/lang/String;

    .line 338
    sget-object v8, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 340
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->g()J

    .line 346
    move-result-wide v8

    .line 347
    invoke-direct {v0, v6, v8, v9}, Landroidx/constraintlayout/compose/r1;->k(Ljava/lang/String;J)J

    .line 350
    move-result-wide v17

    .line 351
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 353
    invoke-static {v6, v4}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 356
    move-result-object v16

    .line 357
    const/16 v21, 0x0

    .line 359
    const/16 v19, 0x0

    .line 361
    const/16 v20, 0x2

    .line 363
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 366
    move-result-object v4

    .line 367
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 369
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 372
    move-result-object v8

    .line 373
    invoke-static {v8, v15}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 376
    move-result-object v8

    .line 377
    invoke-static {v12, v15}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 380
    move-result v9

    .line 381
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 384
    move-result-object v10

    .line 385
    invoke-static {v12, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 388
    move-result-object v4

    .line 389
    sget-object v11, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 391
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 394
    move-result-object v13

    .line 395
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 398
    move-result-object v14

    .line 399
    if-eqz v14, :cond_f

    .line 401
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->A()V

    .line 404
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 407
    move-result v14

    .line 408
    if-eqz v14, :cond_c

    .line 410
    invoke-interface {v12, v13}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 413
    goto :goto_8

    .line 414
    :cond_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->v()V

    .line 417
    :goto_8
    invoke-static {v11, v12, v8, v12, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 420
    move-result-object v8

    .line 421
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 424
    move-result v10

    .line 425
    if-nez v10, :cond_d

    .line 427
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 430
    move-result-object v10

    .line 431
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    move-result-object v13

    .line 435
    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 438
    move-result v10

    .line 439
    if-nez v10, :cond_e

    .line 441
    :cond_d
    invoke-static {v9, v12, v9, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 444
    :cond_e
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 447
    move-result-object v8

    .line 448
    invoke-static {v12, v4, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 451
    int-to-float v4, v7

    .line 452
    invoke-static {v6, v4}, Landroidx/compose/foundation/layout/d8;->s(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 455
    move-result-object v4

    .line 456
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 459
    move-result-object v3

    .line 460
    invoke-direct {v0, v3}, Landroidx/constraintlayout/compose/r1;->u(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;

    .line 463
    move-result-object v3

    .line 464
    const/4 v10, 0x0

    .line 465
    const/4 v11, 0x0

    .line 466
    const/4 v6, 0x0

    .line 467
    const/4 v7, 0x0

    .line 468
    const/4 v8, 0x0

    .line 469
    const/4 v9, 0x0

    .line 470
    const/16 v13, 0x30

    .line 472
    const/16 v14, 0x1f8

    .line 474
    move-object/from16 v26, v5

    .line 476
    move-object v5, v3

    .line 477
    move-object/from16 v3, v26

    .line 479
    invoke-static/range {v3 .. v14}, Landroidx/compose/foundation/text/y1;->C(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V

    .line 482
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->y()V

    .line 485
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 488
    goto/16 :goto_6

    .line 490
    :cond_f
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 493
    const/4 v1, 0x0

    .line 494
    throw v1

    .line 495
    :sswitch_3
    move/from16 v23, v14

    .line 497
    move/from16 p1, v15

    .line 499
    move v15, v13

    .line 500
    const-string v6, "textfield"

    .line 502
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 505
    move-result v5

    .line 506
    if-nez v5, :cond_10

    .line 508
    goto/16 :goto_7

    .line 510
    :cond_10
    const v5, -0xc5532fe

    .line 513
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 516
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 519
    move-result-object v3

    .line 520
    invoke-virtual {v3, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 523
    move-result-object v3

    .line 524
    check-cast v3, Ljava/lang/String;

    .line 526
    if-nez v3, :cond_11

    .line 528
    move-object v3, v9

    .line 529
    :cond_11
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 531
    invoke-static {v5, v4}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 534
    move-result-object v5

    .line 535
    sget-object v4, Landroidx/constraintlayout/compose/r1$b;->b:Landroidx/constraintlayout/compose/r1$b;

    .line 537
    const/16 v18, 0x0

    .line 539
    const/16 v20, 0x30

    .line 541
    const/4 v6, 0x0

    .line 542
    const/4 v7, 0x0

    .line 543
    const/4 v8, 0x0

    .line 544
    const/4 v9, 0x0

    .line 545
    const/4 v10, 0x0

    .line 546
    const/4 v11, 0x0

    .line 547
    move-object/from16 v19, v12

    .line 549
    const/4 v12, 0x0

    .line 550
    const/4 v13, 0x0

    .line 551
    const/4 v14, 0x0

    .line 552
    move/from16 v16, v15

    .line 554
    const/4 v15, 0x0

    .line 555
    move/from16 v17, v16

    .line 557
    const/16 v16, 0x0

    .line 559
    move/from16 v21, v17

    .line 561
    const/16 v17, 0x0

    .line 563
    move/from16 v22, v21

    .line 565
    const/16 v21, 0x0

    .line 567
    move/from16 v24, v22

    .line 569
    const v22, 0xfff8

    .line 572
    move/from16 v25, v24

    .line 574
    move/from16 v24, p1

    .line 576
    invoke-static/range {v3 .. v22}, Landroidx/compose/foundation/text/b1;->G(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 579
    move-object/from16 v12, v19

    .line 581
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 584
    goto/16 :goto_b

    .line 586
    :sswitch_4
    move/from16 v25, v13

    .line 588
    move/from16 v23, v14

    .line 590
    move/from16 v24, v15

    .line 592
    const-string v6, "button"

    .line 594
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 597
    move-result v5

    .line 598
    if-nez v5, :cond_12

    .line 600
    goto :goto_a

    .line 601
    :cond_12
    const v5, -0xc6e65c7

    .line 604
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 607
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 610
    move-result-object v5

    .line 611
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 614
    move-result-object v5

    .line 615
    check-cast v5, Ljava/lang/String;

    .line 617
    if-nez v5, :cond_13

    .line 619
    goto :goto_9

    .line 620
    :cond_13
    move-object v9, v5

    .line 621
    :goto_9
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 624
    move-result-object v5

    .line 625
    invoke-virtual {v5, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 628
    move-result-object v5

    .line 629
    check-cast v5, Ljava/lang/String;

    .line 631
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 633
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 636
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->g()J

    .line 639
    move-result-wide v10

    .line 640
    invoke-direct {v0, v5, v10, v11}, Landroidx/constraintlayout/compose/r1;->k(Ljava/lang/String;J)J

    .line 643
    move-result-wide v14

    .line 644
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 646
    invoke-static {v5, v4}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 649
    move-result-object v4

    .line 650
    const/16 v5, 0x14

    .line 652
    invoke-static {v5}, Landroidx/compose/foundation/shape/o;->c(I)Landroidx/compose/foundation/shape/n;

    .line 655
    move-result-object v5

    .line 656
    invoke-static {v4, v5}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 659
    move-result-object v13

    .line 660
    const/16 v18, 0x0

    .line 662
    const/16 v16, 0x0

    .line 664
    const/16 v17, 0x2

    .line 666
    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 669
    move-result-object v4

    .line 670
    int-to-float v5, v7

    .line 671
    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/d8;->s(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 674
    move-result-object v4

    .line 675
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/b$a;->b()Ljava/util/HashMap;

    .line 678
    move-result-object v3

    .line 679
    invoke-direct {v0, v3}, Landroidx/constraintlayout/compose/r1;->u(Ljava/util/HashMap;)Landroidx/compose/ui/text/v4;

    .line 682
    move-result-object v5

    .line 683
    const/4 v10, 0x0

    .line 684
    const/4 v11, 0x0

    .line 685
    const/4 v6, 0x0

    .line 686
    const/4 v7, 0x0

    .line 687
    const/4 v8, 0x0

    .line 688
    move-object v3, v9

    .line 689
    const/4 v9, 0x0

    .line 690
    const/4 v13, 0x0

    .line 691
    const/16 v14, 0x1f8

    .line 693
    invoke-static/range {v3 .. v14}, Landroidx/compose/foundation/text/y1;->C(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V

    .line 696
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 699
    goto :goto_b

    .line 700
    :goto_a
    const v3, -0xc4b476a

    .line 703
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 706
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 709
    :goto_b
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 712
    :goto_c
    add-int/lit8 v14, v23, 0x1

    .line 714
    move/from16 v15, v24

    .line 716
    move/from16 v13, v25

    .line 718
    goto/16 :goto_3

    .line 720
    :cond_14
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 723
    move-result v2

    .line 724
    if-eqz v2, :cond_15

    .line 726
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 729
    :cond_15
    :goto_d
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 732
    move-result-object v2

    .line 733
    if-eqz v2, :cond_16

    .line 735
    new-instance v3, Landroidx/constraintlayout/compose/r1$c;

    .line 737
    invoke-direct {v3, v0, v1}, Landroidx/constraintlayout/compose/r1$c;-><init>(Landroidx/constraintlayout/compose/r1;I)V

    .line 740
    check-cast v2, Landroidx/compose/runtime/m6;

    .line 742
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 745
    :cond_16
    return-void

    .line 147
    nop

    :sswitch_data_0
    .sparse-switch
        -0x521dd8ce -> :sswitch_4
        -0x3d7a7013 -> :sswitch_3
        0x17dcb -> :sswitch_2
        0x36452d -> :sswitch_1
        0x5faa95b -> :sswitch_0
    .end sparse-switch
.end method

.method public final i(Landroidx/compose/foundation/layout/h0;FLandroidx/compose/runtime/h0;I)V
    .locals 5
    .param p1    # Landroidx/compose/foundation/layout/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, 0x7ec0f4c2

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    const/16 v3, 0x20

    .line 28
    if-nez v2, :cond_3

    .line 30
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 36
    move v2, v3

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 40
    :goto_2
    or-int/2addr v1, v2

    .line 41
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 43
    if-nez v2, :cond_5

    .line 45
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 51
    const/16 v2, 0x100

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v2, 0x80

    .line 56
    :goto_3
    or-int/2addr v1, v2

    .line 57
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 59
    const/16 v4, 0x92

    .line 61
    if-ne v2, v4, :cond_7

    .line 63
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->n()Z

    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_6

    .line 69
    goto :goto_4

    .line 70
    :cond_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 73
    goto :goto_6

    .line 74
    :cond_7
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_8

    .line 80
    const/4 v2, -0x1

    .line 81
    const-string v4, "androidx.constraintlayout.compose.Measurer.drawDebugBounds (ConstraintLayout.kt:2076)"

    .line 83
    invoke-static {v0, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 86
    :cond_8
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 88
    invoke-interface {p1, v0}, Landroidx/compose/foundation/layout/h0;->f(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 91
    move-result-object v0

    .line 92
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 95
    move-result v2

    .line 96
    and-int/lit8 v1, v1, 0x70

    .line 98
    const/4 v4, 0x0

    .line 99
    if-ne v1, v3, :cond_9

    .line 101
    const/4 v1, 0x1

    .line 102
    goto :goto_5

    .line 103
    :cond_9
    move v1, v4

    .line 104
    :goto_5
    or-int/2addr v1, v2

    .line 105
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 108
    move-result-object v2

    .line 109
    if-nez v1, :cond_a

    .line 111
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 113
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 116
    move-result-object v1

    .line 117
    if-ne v2, v1, :cond_b

    .line 119
    :cond_a
    new-instance v2, Landroidx/constraintlayout/compose/r1$d;

    .line 121
    invoke-direct {v2, p0, p2}, Landroidx/constraintlayout/compose/r1$d;-><init>(Landroidx/constraintlayout/compose/r1;F)V

    .line 124
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 127
    :cond_b
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 129
    invoke-static {v0, v2, p3, v4}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_c

    .line 138
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 141
    :cond_c
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 144
    move-result-object p3

    .line 145
    if-eqz p3, :cond_d

    .line 147
    new-instance v0, Landroidx/constraintlayout/compose/r1$e;

    .line 149
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/constraintlayout/compose/r1$e;-><init>(Landroidx/constraintlayout/compose/r1;Landroidx/compose/foundation/layout/h0;FI)V

    .line 152
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 154
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 157
    :cond_d
    return-void
.end method

.method public final j(Landroidx/compose/ui/graphics/drawscope/f;F)V
    .locals 36
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 5
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    mul-float v1, v1, p2

    .line 12
    iget-object v2, v0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 14
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 17
    move-result v2

    .line 18
    int-to-float v2, v2

    .line 19
    mul-float v2, v2, p2

    .line 21
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 24
    move-result-wide v3

    .line 25
    invoke-static {v3, v4}, Lo0/n;->t(J)F

    .line 28
    move-result v3

    .line 29
    sub-float/2addr v3, v1

    .line 30
    const/high16 v4, 0x40000000    # 2.0f

    .line 32
    div-float/2addr v3, v4

    .line 33
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 36
    move-result-wide v5

    .line 37
    invoke-static {v5, v6}, Lo0/n;->m(J)F

    .line 40
    move-result v5

    .line 41
    sub-float/2addr v5, v2

    .line 42
    div-float/2addr v5, v4

    .line 43
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 45
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->l()J

    .line 51
    move-result-wide v7

    .line 52
    invoke-static {v3, v5}, Lo0/h;->a(FF)J

    .line 55
    move-result-wide v9

    .line 56
    add-float v4, v3, v1

    .line 58
    invoke-static {v4, v5}, Lo0/h;->a(FF)J

    .line 61
    move-result-wide v11

    .line 62
    const/16 v17, 0x0

    .line 64
    const/16 v18, 0x0

    .line 66
    const/4 v13, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    const/4 v15, 0x0

    .line 69
    const/16 v16, 0x0

    .line 71
    const/16 v19, 0x1f8

    .line 73
    const/16 v20, 0x0

    .line 75
    move-object/from16 v6, p1

    .line 77
    invoke-static/range {v6 .. v20}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 80
    invoke-static {v4, v5}, Lo0/h;->a(FF)J

    .line 83
    move-result-wide v9

    .line 84
    add-float v6, v5, v2

    .line 86
    invoke-static {v4, v6}, Lo0/h;->a(FF)J

    .line 89
    move-result-wide v11

    .line 90
    move v0, v6

    .line 91
    move-object/from16 v6, p1

    .line 93
    invoke-static/range {v6 .. v20}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 96
    invoke-static {v4, v0}, Lo0/h;->a(FF)J

    .line 99
    move-result-wide v9

    .line 100
    invoke-static {v3, v0}, Lo0/h;->a(FF)J

    .line 103
    move-result-wide v11

    .line 104
    invoke-static/range {v6 .. v20}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 107
    invoke-static {v3, v0}, Lo0/h;->a(FF)J

    .line 110
    move-result-wide v9

    .line 111
    invoke-static {v3, v5}, Lo0/h;->a(FF)J

    .line 114
    move-result-wide v11

    .line 115
    invoke-static/range {v6 .. v20}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 118
    const/4 v0, 0x1

    .line 119
    int-to-float v0, v0

    .line 120
    add-float/2addr v3, v0

    .line 121
    add-float/2addr v5, v0

    .line 122
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 125
    move-result-wide v22

    .line 126
    invoke-static {v3, v5}, Lo0/h;->a(FF)J

    .line 129
    move-result-wide v24

    .line 130
    add-float/2addr v1, v3

    .line 131
    invoke-static {v1, v5}, Lo0/h;->a(FF)J

    .line 134
    move-result-wide v26

    .line 135
    const/16 v32, 0x0

    .line 137
    const/16 v33, 0x0

    .line 139
    const/16 v28, 0x0

    .line 141
    const/16 v29, 0x0

    .line 143
    const/16 v30, 0x0

    .line 145
    const/16 v31, 0x0

    .line 147
    const/16 v34, 0x1f8

    .line 149
    const/16 v35, 0x0

    .line 151
    move-object/from16 v21, p1

    .line 153
    invoke-static/range {v21 .. v35}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 156
    invoke-static {v1, v5}, Lo0/h;->a(FF)J

    .line 159
    move-result-wide v24

    .line 160
    add-float/2addr v2, v5

    .line 161
    invoke-static {v1, v2}, Lo0/h;->a(FF)J

    .line 164
    move-result-wide v26

    .line 165
    invoke-static/range {v21 .. v35}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 168
    invoke-static {v1, v2}, Lo0/h;->a(FF)J

    .line 171
    move-result-wide v24

    .line 172
    invoke-static {v3, v2}, Lo0/h;->a(FF)J

    .line 175
    move-result-wide v26

    .line 176
    invoke-static/range {v21 .. v35}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 179
    invoke-static {v3, v2}, Lo0/h;->a(FF)J

    .line 182
    move-result-wide v24

    .line 183
    invoke-static {v3, v5}, Lo0/h;->a(FF)J

    .line 186
    move-result-wide v26

    .line 187
    invoke-static/range {v21 .. v35}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 190
    return-void
.end method

.method public final m()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/r1;->j:F

    .line 3
    return v0
.end method

.method protected final n()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/constraintlayout/core/state/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected final q()Landroidx/constraintlayout/compose/o1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 3
    return-object v0
.end method

.method protected final r()Ljava/util/Map;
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
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method protected final s()Landroidx/constraintlayout/core/widgets/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    return-object v0
.end method

.method protected final t()Landroidx/constraintlayout/compose/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 3
    return-object v0
.end method

.method public final x(Landroidx/constraintlayout/compose/a0;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/compose/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/compose/e1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/e1;

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->k:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/compose/e1;->S(Ljava/util/ArrayList;)V

    .line 12
    :cond_0
    return-void
.end method

.method public final y(Landroidx/compose/ui/layout/t2$a;Ljava/util/List;)V
    .locals 12
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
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
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 12
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    move-result v2

    .line 20
    move v3, v1

    .line 21
    :goto_0
    if-ge v3, v2, :cond_1

    .line 23
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 29
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 32
    move-result-object v5

    .line 33
    instance-of v6, v5, Landroidx/compose/ui/layout/e1;

    .line 35
    if-eqz v6, :cond_0

    .line 37
    new-instance v6, Landroidx/constraintlayout/core/state/v;

    .line 39
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 41
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/v;->E()Landroidx/constraintlayout/core/state/v;

    .line 44
    move-result-object v4

    .line 45
    invoke-direct {v6, v4}, Landroidx/constraintlayout/core/state/v;-><init>(Landroidx/constraintlayout/core/state/v;)V

    .line 48
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 50
    invoke-interface {v4, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 59
    move-result v0

    .line 60
    :goto_1
    const/4 v2, 0x0

    .line 61
    if-ge v1, v0, :cond_9

    .line 63
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 69
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 71
    invoke-interface {v4, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 74
    move-result v4

    .line 75
    if-nez v4, :cond_4

    .line 77
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 79
    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Ljava/lang/Iterable;

    .line 85
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    move-result-object v4

    .line 89
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_3

    .line 95
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    move-result-object v5

    .line 99
    move-object v6, v5

    .line 100
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 102
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 105
    move-result-object v7

    .line 106
    if-eqz v7, :cond_2

    .line 108
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 111
    move-result-object v6

    .line 112
    invoke-static {v3}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 115
    move-result-object v7

    .line 116
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_2

    .line 122
    move-object v2, v5

    .line 123
    :cond_3
    check-cast v2, Landroidx/compose/ui/layout/e1;

    .line 125
    if-nez v2, :cond_5

    .line 127
    move-object v5, p1

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    move-object v2, v3

    .line 130
    :cond_5
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 132
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    move-result-object v4

    .line 136
    move-object v7, v4

    .line 137
    check-cast v7, Landroidx/constraintlayout/core/state/v;

    .line 139
    if-nez v7, :cond_6

    .line 141
    goto :goto_3

    .line 142
    :cond_6
    iget-object v4, p0, Landroidx/constraintlayout/compose/r1;->d:Ljava/util/Map;

    .line 144
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    move-result-object v2

    .line 148
    move-object v6, v2

    .line 149
    check-cast v6, Landroidx/compose/ui/layout/t2;

    .line 151
    if-nez v6, :cond_7

    .line 153
    goto :goto_3

    .line 154
    :cond_7
    iget-object v2, p0, Landroidx/constraintlayout/compose/r1;->f:Ljava/util/Map;

    .line 156
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 159
    move-result v2

    .line 160
    if-nez v2, :cond_8

    .line 162
    sget-object v2, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 164
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 167
    move-result v4

    .line 168
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 171
    move-result v5

    .line 172
    invoke-virtual {v2, v4, v5}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 175
    move-result-wide v4

    .line 176
    invoke-interface {v3, v4, v5}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 179
    move-result-object v6

    .line 180
    const/4 v11, 0x0

    .line 181
    const-wide/16 v8, 0x0

    .line 183
    const/4 v10, 0x4

    .line 184
    move-object v5, p1

    .line 185
    invoke-static/range {v5 .. v11}, Landroidx/constraintlayout/compose/u;->D(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/constraintlayout/core/state/v;JILjava/lang/Object;)V

    .line 188
    goto :goto_2

    .line 189
    :cond_8
    move-object v5, p1

    .line 190
    const/4 v11, 0x0

    .line 191
    const-wide/16 v8, 0x0

    .line 193
    const/4 v10, 0x4

    .line 194
    invoke-static/range {v5 .. v11}, Landroidx/constraintlayout/compose/u;->D(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/constraintlayout/core/state/v;JILjava/lang/Object;)V

    .line 197
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 199
    move-object p1, v5

    .line 200
    goto/16 :goto_1

    .line 202
    :cond_9
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->b:Landroidx/constraintlayout/compose/o1;

    .line 204
    if-eqz p1, :cond_a

    .line 206
    invoke-interface {p1}, Landroidx/constraintlayout/compose/o1;->t()Landroidx/constraintlayout/compose/n1;

    .line 209
    move-result-object v2

    .line 210
    :cond_a
    sget-object p1, Landroidx/constraintlayout/compose/n1;->BOUNDS:Landroidx/constraintlayout/compose/n1;

    .line 212
    if-ne v2, p1, :cond_b

    .line 214
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/r1;->f()V

    .line 217
    :cond_b
    :goto_3
    return-void
.end method

.method public final z(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;I)J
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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/constraintlayout/compose/a0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;I)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p5}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 10
    move-result p3

    .line 11
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 14
    move-result p1

    .line 15
    invoke-static {p3, p1}, Landroidx/compose/ui/unit/w;->a(II)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1

    .line 20
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 22
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 31
    move-result v2

    .line 32
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 35
    move-result-object v2

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 40
    move-result-object v2

    .line 41
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 48
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->L(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 51
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 53
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 59
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 62
    move-result v2

    .line 63
    invoke-static {v2}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 66
    move-result-object v2

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 71
    move-result-object v2

    .line 72
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 75
    move-result v3

    .line 76
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/state/e;->z(I)Landroidx/constraintlayout/core/state/e;

    .line 79
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/state/k;->H(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 82
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 84
    iget-object v1, v1, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 86
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/a;->Y()Landroidx/constraintlayout/core/state/e;

    .line 89
    move-result-object v1

    .line 90
    iget-object v2, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 92
    iget-object v3, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 94
    const/4 v4, 0x0

    .line 95
    invoke-virtual {v1, v2, v3, v4}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 98
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 100
    iget-object v1, v1, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 102
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/a;->G()Landroidx/constraintlayout/core/state/e;

    .line 105
    move-result-object v1

    .line 106
    iget-object v2, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 108
    iget-object v3, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 110
    const/4 v5, 0x1

    .line 111
    invoke-virtual {v1, v2, v3, v5}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 114
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 116
    invoke-virtual {v1, p1, p2}, Landroidx/constraintlayout/compose/x2;->Y(J)V

    .line 119
    iget-object v1, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 121
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 123
    if-ne p3, v2, :cond_3

    .line 125
    move v4, v5

    .line 126
    :cond_3
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/state/k;->J(Z)V

    .line 129
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/r1;->A()V

    .line 132
    invoke-interface/range {p4 .. p5}, Landroidx/constraintlayout/compose/a0;->m(Ljava/util/List;)Z

    .line 135
    move-result p3

    .line 136
    if-eqz p3, :cond_4

    .line 138
    iget-object p3, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 140
    invoke-virtual {p3}, Landroidx/constraintlayout/core/state/k;->D()V

    .line 143
    iget-object p3, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 145
    invoke-interface {p4, p3, p5}, Landroidx/constraintlayout/compose/a0;->a(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 148
    iget-object p3, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 150
    invoke-static {p3, p5}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 153
    iget-object p3, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 155
    iget-object p4, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 157
    invoke-virtual {p3, p4}, Landroidx/constraintlayout/core/state/k;->a(Landroidx/constraintlayout/core/widgets/f;)V

    .line 160
    goto :goto_2

    .line 161
    :cond_4
    iget-object p3, p0, Landroidx/constraintlayout/compose/r1;->g:Landroidx/constraintlayout/compose/x2;

    .line 163
    invoke-static {p3, p5}, Landroidx/constraintlayout/compose/u;->w(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V

    .line 166
    :goto_2
    invoke-virtual/range {p0 .. p2}, Landroidx/constraintlayout/compose/r1;->e(J)V

    .line 169
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 171
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/f;->b3()V

    .line 174
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 176
    move/from16 p2, p6

    .line 178
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/f;->W2(I)V

    .line 181
    iget-object v0, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 183
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/f;->I2()I

    .line 186
    move-result v1

    .line 187
    const/4 v6, 0x0

    .line 188
    const/4 v7, 0x0

    .line 189
    const/4 v2, 0x0

    .line 190
    const/4 v3, 0x0

    .line 191
    const/4 v4, 0x0

    .line 192
    const/4 v5, 0x0

    .line 193
    const/4 v8, 0x0

    .line 194
    const/4 v9, 0x0

    .line 195
    invoke-virtual/range {v0 .. v9}, Landroidx/constraintlayout/core/widgets/f;->R2(IIIIIIIII)J

    .line 198
    iget-object p1, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 200
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 203
    move-result p1

    .line 204
    iget-object p2, p0, Landroidx/constraintlayout/compose/r1;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 206
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 209
    move-result p2

    .line 210
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->a(II)J

    .line 213
    move-result-wide p1

    .line 214
    return-wide p1
.end method
